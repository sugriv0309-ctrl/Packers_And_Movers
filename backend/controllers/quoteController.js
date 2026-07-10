const asyncHandler = require("express-async-handler");
const Quote = require("../models/Quote");
const Booking = require("../models/Booking");
const Notification = require("../models/Notification");

// @desc    Get all quotes submitted for a booking
// @route   GET /api/quotes/booking/:bookingId
// @access  Private (customer who owns the booking)
const getQuotesForBooking = asyncHandler(async (req, res) => {
  const booking = await Booking.findById(req.params.bookingId);
  if (!booking) {
    res.status(404);
    throw new Error("Booking not found");
  }
  if (booking.customer.toString() !== req.user._id.toString()) {
    res.status(403);
    throw new Error("Not authorized");
  }

  const quotes = await Quote.find({ booking: booking._id, status: "pending" })
    .populate("mover", "name phone avatar")
    .sort("price");

  res.json({ success: true, count: quotes.length, data: quotes });
});

// @desc    Customer accepts a specific quote -> assigns mover to the booking
// @route   PUT /api/quotes/:id/accept
// @access  Private (customer)
const acceptQuote = asyncHandler(async (req, res) => {
  const quote = await Quote.findById(req.params.id);
  if (!quote) {
    res.status(404);
    throw new Error("Quote not found");
  }

  const booking = await Booking.findById(quote.booking);
  if (!booking || booking.customer.toString() !== req.user._id.toString()) {
    res.status(403);
    throw new Error("Not authorized");
  }
  if (booking.assignedMover) {
    res.status(400);
    throw new Error("A mover has already been assigned to this booking");
  }

  quote.status = "accepted";
  await quote.save();

  // Reject all other pending quotes on this booking
  await Quote.updateMany(
    { booking: booking._id, _id: { $ne: quote._id }, status: "pending" },
    { $set: { status: "rejected" } }
  );

  booking.assignedMover = quote.mover;
  booking.acceptedQuote = quote._id;
  booking.finalPrice = quote.price;
  booking.status = "mover_assigned";
  booking.statusHistory.push({ status: "mover_assigned", note: "Customer accepted a quote" });
  await booking.save();

  await Notification.create({
    user: quote.mover,
    title: "Your quote was accepted!",
    message: `The customer accepted your quote of ₹${quote.price}. Get ready for the move.`,
    type: "quote_accepted",
    relatedBooking: booking._id,
  });

  res.json({ success: true, data: booking });
});

module.exports = { getQuotesForBooking, acceptQuote };
