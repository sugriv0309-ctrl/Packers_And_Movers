const asyncHandler = require("express-async-handler");
const User = require("../models/User");
const MoverProfile = require("../models/MoverProfile");
const Booking = require("../models/Booking");
const Payment = require("../models/Payment");

// @desc    List all movers pending verification
// @route   GET /api/admin/movers/pending
// @access  Private (admin)
const getPendingMovers = asyncHandler(async (req, res) => {
  const profiles = await MoverProfile.find({ "verification.status": { $in: ["pending", "under_review"] } })
    .populate("user", "name email phone")
    .sort("-createdAt");
  res.json({ success: true, count: profiles.length, data: profiles });
});

// @desc    Approve or reject a mover's verification
// @route   PUT /api/admin/movers/:id/verify
// @access  Private (admin)
const verifyMover = asyncHandler(async (req, res) => {
  const { status, remarks } = req.body; // status: "verified" | "rejected"
  if (!["verified", "rejected"].includes(status)) {
    res.status(400);
    throw new Error("status must be 'verified' or 'rejected'");
  }

  const profile = await MoverProfile.findByIdAndUpdate(
    req.params.id,
    {
      $set: {
        "verification.status": status,
        "verification.remarks": remarks || "",
        "verification.verifiedAt": status === "verified" ? new Date() : null,
      },
    },
    { new: true }
  );

  if (!profile) {
    res.status(404);
    throw new Error("Mover profile not found");
  }

  res.json({ success: true, data: profile });
});

// @desc    List all users (filterable by role) for admin management
// @route   GET /api/admin/users?role=customer|mover
// @access  Private (admin)
const getAllUsers = asyncHandler(async (req, res) => {
  const filter = {};
  if (req.query.role) filter.role = req.query.role;
  const users = await User.find(filter).sort("-createdAt");
  res.json({ success: true, count: users.length, data: users });
});

// @desc    Activate/deactivate a user account
// @route   PUT /api/admin/users/:id/status
// @access  Private (admin)
const toggleUserStatus = asyncHandler(async (req, res) => {
  const user = await User.findById(req.params.id);
  if (!user) {
    res.status(404);
    throw new Error("User not found");
  }
  user.isActive = req.body.isActive;
  await user.save();
  res.json({ success: true, data: { _id: user._id, isActive: user.isActive } });
});

// @desc    Get all bookings across the platform (for oversight/disputes)
// @route   GET /api/admin/bookings?status=
// @access  Private (admin)
const getAllBookings = asyncHandler(async (req, res) => {
  const filter = {};
  if (req.query.status) filter.status = req.query.status;
  const bookings = await Booking.find(filter)
    .populate("customer", "name phone")
    .populate("assignedMover", "name phone")
    .sort("-createdAt")
    .limit(200);
  res.json({ success: true, count: bookings.length, data: bookings });
});

// @desc    Platform-wide analytics summary for the admin dashboard
// @route   GET /api/admin/analytics
// @access  Private (admin)
const getAnalytics = asyncHandler(async (req, res) => {
  const [totalCustomers, totalMovers, verifiedMovers, totalBookings, completedBookings, revenueAgg] =
    await Promise.all([
      User.countDocuments({ role: "customer" }),
      User.countDocuments({ role: "mover" }),
      MoverProfile.countDocuments({ "verification.status": "verified" }),
      Booking.countDocuments({}),
      Booking.countDocuments({ status: "completed" }),
      Payment.aggregate([
        { $match: { status: "paid" } },
        {
          $group: {
            _id: null,
            totalRevenue: { $sum: "$amount" },
            totalCommission: { $sum: "$commissionAmount" },
          },
        },
      ]),
    ]);

  res.json({
    success: true,
    data: {
      totalCustomers,
      totalMovers,
      verifiedMovers,
      totalBookings,
      completedBookings,
      totalRevenue: revenueAgg[0]?.totalRevenue || 0,
      totalCommissionEarned: revenueAgg[0]?.totalCommission || 0,
    },
  });
});

module.exports = {
  getPendingMovers,
  verifyMover,
  getAllUsers,
  toggleUserStatus,
  getAllBookings,
  getAnalytics,
};
