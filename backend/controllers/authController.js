const asyncHandler = require("express-async-handler");
const User = require("../models/User");
const MoverProfile = require("../models/MoverProfile");
const generateToken = require("../utils/generateToken");

// @desc    Register a new user (customer or mover)
// @route   POST /api/auth/register
// @access  Public
const register = asyncHandler(async (req, res) => {
  const { name, email, phone, password, role } = req.body;

  if (!name || !email || !phone || !password) {
    res.status(400);
    throw new Error("Please provide name, email, phone and password");
  }

  const userExists = await User.findOne({ $or: [{ email }, { phone }] });
  if (userExists) {
    res.status(400);
    throw new Error("An account with this email or phone already exists");
  }

  // Admin accounts are never created through public registration
  const safeRole = role === "mover" ? "mover" : "customer";

  const user = await User.create({ name, email, phone, password, role: safeRole });

  if (safeRole === "mover") {
    await MoverProfile.create({ user: user._id });
  }

  res.status(201).json({
    success: true,
    data: {
      _id: user._id,
      name: user.name,
      email: user.email,
      phone: user.phone,
      role: user.role,
      token: generateToken(user._id, user.role),
    },
  });
});

// @desc    Login with email + password
// @route   POST /api/auth/login
// @access  Public
const login = asyncHandler(async (req, res) => {
  const { email, password } = req.body;

  const user = await User.findOne({ email }).select("+password");
  if (!user || !(await user.matchPassword(password))) {
    res.status(401);
    throw new Error("Invalid email or password");
  }

  if (!user.isActive) {
    res.status(403);
    throw new Error("This account has been deactivated. Contact support.");
  }

  res.json({
    success: true,
    data: {
      _id: user._id,
      name: user.name,
      email: user.email,
      phone: user.phone,
      role: user.role,
      token: generateToken(user._id, user.role),
    },
  });
});

// @desc    Get current logged-in user's profile
// @route   GET /api/auth/me
// @access  Private
const getMe = asyncHandler(async (req, res) => {
  const user = await User.findById(req.user._id);
  let moverProfile = null;
  if (user.role === "mover") {
    moverProfile = await MoverProfile.findOne({ user: user._id });
  }
  res.json({ success: true, data: { user, moverProfile } });
});

// @desc    Update FCM token for push notifications
// @route   PUT /api/auth/fcm-token
// @access  Private
const updateFcmToken = asyncHandler(async (req, res) => {
  req.user.fcmToken = req.body.fcmToken || "";
  await req.user.save();
  res.json({ success: true, message: "FCM token updated" });
});

module.exports = { register, login, getMe, updateFcmToken };
