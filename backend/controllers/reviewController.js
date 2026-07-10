const asyncHandler = require("express-async-handler");
const Review = require("../models/Review");
const Booking = require("../models/Booking");
const MoverProfile = require("../models/MoverProfile");

// @desc    Submit a review for a completed booking
// @route   POST /api/reviews
// @access  Private (customer)
const createReview = asyncHandler(async (req, res) => {
  const { bookingId, rating, comment } = req.body;

  const booking = await Booking.findById(bookingId);
  if (!booking) {
    res.status(404);
    throw new Error("Booking not found");
  }
  if (booking.customer.toString() !== req.user._id.toString()) {
    res.status(403);
    throw new Error("Not authorized");
  }
  if (booking.status !== "completed") {
    res.status(400);
    throw new Error("You can only review a completed booking");
  }
  if (booking.review) {
    res.status(400);
    throw new Error("This booking has already been reviewed");
  }

  const review = await Review.create({
    booking: booking._id,
    customer: req.user._id,
    mover: booking.assignedMover,
    rating,
    comment,
  });

  booking.review = review._id;
  await booking.save();

  const profile = await MoverProfile.findOne({ user: booking.assignedMover });
  if (profile) {
    const newCount = profile.ratingCount + 1;
    const newAverage = (profile.ratingAverage * profile.ratingCount + rating) / newCount;
    profile.ratingCount = newCount;
    profile.ratingAverage = Math.round(newAverage * 10) / 10;
    await profile.save();
  }

  res.status(201).json({ success: true, data: review });
});

// @desc    Get all reviews for a mover (shown on their public profile)
// @route   GET /api/reviews/mover/:moverId
// @access  Public
const getMoverReviews = asyncHandler(async (req, res) => {
  const reviews = await Review.find({ mover: req.params.moverId })
    .populate("customer", "name")
    .sort("-createdAt");
  res.json({ success: true, count: reviews.length, data: reviews });
});

module.exports = { createReview, getMoverReviews };
