const asyncHandler = require("express-async-handler");
const Booking = require("../models/Booking");
const Quote = require("../models/Quote");
const Notification = require("../models/Notification");
const MoverProfile = require("../models/MoverProfile");
const { calculateEstimate } = require("../utils/pricingEngine");

// @desc    Customer creates a new move request
// @route   POST /api/bookings
// @access  Private (customer)
const createBooking = asyncHandler(async (req, res) => {
  const {
    pickupAddress,
    dropAddress,
    moveDate,
    homeSize,
    packingType,
    inventory,
    additionalServices,
  } = req.body;

  if (!pickupAddress || !dropAddress || !moveDate || !homeSize) {
    res.status(400);
    throw new Error("pickupAddress, dropAddress, moveDate and homeSize are required");
  }

  const bookingDraft = { pickupAddress, dropAddress, homeSize, packingType, additionalServices };
  const estimatedPrice = calculateEstimate(bookingDraft);

  const booking = await Booking.create({
    customer: req.user._id,
    pickupAddress,
    dropAddress,
    moveDate,
    homeSize,
    packingType,
    inventory,
    additionalServices,
    estimatedPrice,
    statusHistory: [{ status: "requested", note: "Booking created by customer" }],
  });

  // Notify movers who service this pickup city and are verified/available
  const eligibleMoverProfiles = await MoverProfile.find({
    "serviceAreas.city": pickupAddress.city,
    "verification.status": "verified",
    isAvailable: true,
  }).select("user");

  const notifications = eligibleMoverProfiles.map((mp) => ({
    user: mp.user,
    title: "New move request nearby",
    message: `A ${homeSize.replace("_", " ")} move from ${pickupAddress.city} is looking for quotes.`,
    type: "booking_update",
    relatedBooking: booking._id,
  }));
  if (notifications.length) await Notification.insertMany(notifications);

  res.status(201).json({ success: true, data: booking });
});

// @desc    Get bookings for the logged-in customer
// @route   GET /api/bookings/my
// @access  Private (customer)
const getMyBookings = asyncHandler(async (req, res) => {
  const bookings = await Booking.find({ customer: req.user._id })
    .populate("assignedMover", "name phone avatar")
    .sort("-createdAt");
  res.json({ success: true, count: bookings.length, data: bookings });
});

// @desc    Get a single booking (customer/assigned mover/admin only)
// @route   GET /api/bookings/:id
// @access  Private
const getBookingById = asyncHandler(async (req, res) => {
  const booking = await Booking.findById(req.params.id)
    .populate("customer", "name phone email")
    .populate("assignedMover", "name phone avatar");

  if (!booking) {
    res.status(404);
    throw new Error("Booking not found");
  }

  const isOwner = booking.customer._id.toString() === req.user._id.toString();
  const isAssignedMover =
    booking.assignedMover && booking.assignedMover._id.toString() === req.user._id.toString();

  if (!isOwner && !isAssignedMover && req.user.role !== "admin") {
    res.status(403);
    throw new Error("Not authorized to view this booking");
  }

  const quotes = await Quote.find({ booking: booking._id }).populate("mover", "name phone avatar");

  res.json({ success: true, data: { booking, quotes } });
});

// @desc    Customer cancels a booking
// @route   PUT /api/bookings/:id/cancel
// @access  Private (customer)
const cancelBooking = asyncHandler(async (req, res) => {
  const booking = await Booking.findById(req.params.id);
  if (!booking) {
    res.status(404);
    throw new Error("Booking not found");
  }
  if (booking.customer.toString() !== req.user._id.toString()) {
    res.status(403);
    throw new Error("Not authorized");
  }
  if (["in_transit", "delivered", "completed"].includes(booking.status)) {
    res.status(400);
    throw new Error("Booking can no longer be cancelled at this stage");
  }

  booking.status = "cancelled";
  booking.cancellation = { cancelledBy: "customer", reason: req.body.reason || "" };
  booking.statusHistory.push({ status: "cancelled", note: req.body.reason || "Cancelled by customer" });
  await booking.save();

  res.json({ success: true, data: booking });
});

// @desc    Update live tracking location (mover pushes GPS updates)
// @route   PUT /api/bookings/:id/tracking
// @access  Private (mover)
const updateTracking = asyncHandler(async (req, res) => {
  const { lat, lng } = req.body;
  const booking = await Booking.findById(req.params.id);
  if (!booking) {
    res.status(404);
    throw new Error("Booking not found");
  }
  if (!booking.assignedMover || booking.assignedMover.toString() !== req.user._id.toString()) {
    res.status(403);
    throw new Error("Not authorized");
  }

  booking.liveTracking = { lat, lng, updatedAt: new Date() };
  await booking.save();

  res.json({ success: true, data: booking.liveTracking });
});

// @desc    Update booking status through the move lifecycle
// @route   PUT /api/bookings/:id/status
// @access  Private (mover)
const updateBookingStatus = asyncHandler(async (req, res) => {
  const { status, note } = req.body;
  const allowed = ["packing_in_progress", "in_transit", "delivered", "completed"];
  if (!allowed.includes(status)) {
    res.status(400);
    throw new Error(`Status must be one of: ${allowed.join(", ")}`);
  }

  const booking = await Booking.findById(req.params.id);
  if (!booking) {
    res.status(404);
    throw new Error("Booking not found");
  }
  if (!booking.assignedMover || booking.assignedMover.toString() !== req.user._id.toString()) {
    res.status(403);
    throw new Error("Not authorized");
  }

  booking.status = status;
  booking.statusHistory.push({ status, note });
  await booking.save();

  await Notification.create({
    user: booking.customer,
    title: "Booking status updated",
    message: `Your move is now: ${status.replace(/_/g, " ")}`,
    type: "booking_update",
    relatedBooking: booking._id,
  });

  if (status === "completed") {
    await MoverProfile.findOneAndUpdate(
      { user: booking.assignedMover },
      { $inc: { totalJobsCompleted: 1 } }
    );
  }

  res.json({ success: true, data: booking });
});

module.exports = {
  createBooking,
  getMyBookings,
  getBookingById,
  cancelBooking,
  updateTracking,
  updateBookingStatus,
};
