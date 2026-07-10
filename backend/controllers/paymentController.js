const asyncHandler = require("express-async-handler");
const Payment = require("../models/Payment");
const Booking = require("../models/Booking");
const MoverProfile = require("../models/MoverProfile");

const DEFAULT_COMMISSION_PERCENT = 10;

// @desc    Initiate payment for a completed booking
// @route   POST /api/payments/initiate
// @access  Private (customer)
// NOTE: This creates a pending payment record and returns amount details.
// Wire up Razorpay/Stripe order-creation here using RAZORPAY_KEY_ID / RAZORPAY_KEY_SECRET
// from .env, then call /api/payments/confirm on the gateway's success webhook/callback.
const initiatePayment = asyncHandler(async (req, res) => {
  const { bookingId, method } = req.body;

  const booking = await Booking.findById(bookingId);
  if (!booking) {
    res.status(404);
    throw new Error("Booking not found");
  }
  if (booking.customer.toString() !== req.user._id.toString()) {
    res.status(403);
    throw new Error("Not authorized");
  }
  if (!booking.assignedMover || !booking.finalPrice) {
    res.status(400);
    throw new Error("Booking does not have a finalized price yet");
  }

  const commissionAmount = Math.round((booking.finalPrice * DEFAULT_COMMISSION_PERCENT) / 100);
  const moverPayout = booking.finalPrice - commissionAmount;

  const payment = await Payment.create({
    booking: booking._id,
    customer: booking.customer,
    mover: booking.assignedMover,
    amount: booking.finalPrice,
    commissionPercent: DEFAULT_COMMISSION_PERCENT,
    commissionAmount,
    moverPayout,
    method: method || "cash",
    status: "pending",
  });

  booking.payment = payment._id;
  await booking.save();

  res.status(201).json({ success: true, data: payment });
});

// @desc    Confirm payment (call after gateway success, or immediately for cash)
// @route   PUT /api/payments/:id/confirm
// @access  Private (customer)
const confirmPayment = asyncHandler(async (req, res) => {
  const { gatewayOrderId, gatewayPaymentId } = req.body;

  const payment = await Payment.findById(req.params.id);
  if (!payment) {
    res.status(404);
    throw new Error("Payment not found");
  }

  payment.status = "paid";
  payment.paidAt = new Date();
  if (gatewayOrderId) payment.gatewayOrderId = gatewayOrderId;
  if (gatewayPaymentId) payment.gatewayPaymentId = gatewayPaymentId;
  await payment.save();

  await MoverProfile.findOneAndUpdate(
    { user: payment.mover },
    { $inc: { walletBalance: payment.moverPayout } }
  );

  const booking = await Booking.findById(payment.booking);
  if (booking && booking.status === "delivered") {
    booking.status = "completed";
    booking.statusHistory.push({ status: "completed", note: "Payment confirmed" });
    await booking.save();
  }

  res.json({ success: true, data: payment });
});

module.exports = { initiatePayment, confirmPayment };
