const asyncHandler = require("express-async-handler");
const Booking = require("../models/Booking");
const Quote = require("../models/Quote");
const MoverProfile = require("../models/MoverProfile");
const Notification = require("../models/Notification");

// @desc    Get open jobs (bookings with status "requested") in mover's service areas
// @route   GET /api/movers/jobs
// @access  Private (mover)
const getAvailableJobs = asyncHandler(async (req, res) => {
  const profile = await MoverProfile.findOne({ user: req.user._id });
  if (!profile) {
    res.status(404);
    throw new Error("Mover profile not found");
  }

  const cities = profile.serviceAreas.map((a) => a.city).filter(Boolean);
  const query = { status: "requested" };
  if (cities.length) query["pickupAddress.city"] = { $in: cities };

  const jobs = await Booking.find(query)
    .populate("customer", "name phone")
    .sort("-createdAt");

  // Exclude jobs this mover already quoted on
  const myQuotedBookingIds = (await Quote.find({ mover: req.user._id }).select("booking")).map((q) =>
    q.booking.toString()
  );
  const filtered = jobs.filter((j) => !myQuotedBookingIds.includes(j._id.toString()));

  res.json({ success: true, count: filtered.length, data: filtered });
});

// @desc    Submit a quote against a booking
// @route   POST /api/movers/jobs/:bookingId/quote
// @access  Private (mover)
const submitQuote = asyncHandler(async (req, res) => {
  const { price, vehicleType, estimatedDurationHours, notes } = req.body;

  const booking = await Booking.findById(req.params.bookingId);
  if (!booking || booking.status !== "requested") {
    res.status(400);
    throw new Error("This booking is no longer accepting quotes");
  }

  const quote = await Quote.create({
    booking: booking._id,
    mover: req.user._id,
    price,
    vehicleType,
    estimatedDurationHours,
    notes,
  });

  booking.status = "quotes_received";
  booking.statusHistory.push({ status: "quotes_received", note: "New quote received" });
  await booking.save();

  await Notification.create({
    user: booking.customer,
    title: "New quote received",
    message: `You received a new quote of ₹${price} for your move.`,
    type: "new_quote",
    relatedBooking: booking._id,
  });

  res.status(201).json({ success: true, data: quote });
});

// @desc    Get jobs currently assigned to this mover (in progress)
// @route   GET /api/movers/jobs/active
// @access  Private (mover)
const getActiveJobs = asyncHandler(async (req, res) => {
  const jobs = await Booking.find({
    assignedMover: req.user._id,
    status: { $in: ["mover_assigned", "packing_in_progress", "in_transit", "delivered"] },
  })
    .populate("customer", "name phone")
    .sort("-createdAt");
  res.json({ success: true, count: jobs.length, data: jobs });
});

// @desc    Get completed job history + earnings
// @route   GET /api/movers/jobs/history
// @access  Private (mover)
const getJobHistory = asyncHandler(async (req, res) => {
  const jobs = await Booking.find({ assignedMover: req.user._id, status: "completed" })
    .populate("customer", "name")
    .sort("-createdAt");
  const profile = await MoverProfile.findOne({ user: req.user._id });
  res.json({
    success: true,
    count: jobs.length,
    data: jobs,
    earnings: {
      walletBalance: profile?.walletBalance || 0,
      totalJobsCompleted: profile?.totalJobsCompleted || 0,
    },
  });
});

// @desc    Update mover profile (vehicles, service areas, company info)
// @route   PUT /api/movers/profile
// @access  Private (mover)
const updateMoverProfile = asyncHandler(async (req, res) => {
  const { companyName, gstNumber, panNumber, yearsInBusiness, vehicles, serviceAreas, isAvailable } =
    req.body;

  const profile = await MoverProfile.findOneAndUpdate(
    { user: req.user._id },
    {
      $set: {
        ...(companyName !== undefined && { companyName }),
        ...(gstNumber !== undefined && { gstNumber }),
        ...(panNumber !== undefined && { panNumber }),
        ...(yearsInBusiness !== undefined && { yearsInBusiness }),
        ...(vehicles !== undefined && { vehicles }),
        ...(serviceAreas !== undefined && { serviceAreas }),
        ...(isAvailable !== undefined && { isAvailable }),
      },
    },
    { new: true, upsert: true }
  );

  res.json({ success: true, data: profile });
});

// @desc    Upload verification documents (URLs from an already-uploaded file, e.g. via /api/upload)
// @route   PUT /api/movers/documents
// @access  Private (mover)
const updateDocuments = asyncHandler(async (req, res) => {
  const { aadharUrl, panUrl, gstCertUrl, vehicleRcUrl } = req.body;
  const profile = await MoverProfile.findOneAndUpdate(
    { user: req.user._id },
    {
      $set: {
        "documents.aadharUrl": aadharUrl,
        "documents.panUrl": panUrl,
        "documents.gstCertUrl": gstCertUrl,
        "documents.vehicleRcUrl": vehicleRcUrl,
        "verification.status": "under_review",
      },
    },
    { new: true }
  );
  res.json({ success: true, data: profile });
});

module.exports = {
  getAvailableJobs,
  submitQuote,
  getActiveJobs,
  getJobHistory,
  updateMoverProfile,
  updateDocuments,
};
