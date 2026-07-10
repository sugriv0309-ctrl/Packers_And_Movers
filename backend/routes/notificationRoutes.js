const express = require("express");
const asyncHandler = require("express-async-handler");
const Notification = require("../models/Notification");
const { protect } = require("../middleware/authMiddleware");

const router = express.Router();

router.get(
  "/",
  protect,
  asyncHandler(async (req, res) => {
    const notifications = await Notification.find({ user: req.user._id }).sort("-createdAt").limit(100);
    res.json({ success: true, count: notifications.length, data: notifications });
  })
);

router.put(
  "/:id/read",
  protect,
  asyncHandler(async (req, res) => {
    const notif = await Notification.findOneAndUpdate(
      { _id: req.params.id, user: req.user._id },
      { isRead: true },
      { new: true }
    );
    if (!notif) {
      res.status(404);
      throw new Error("Notification not found");
    }
    res.json({ success: true, data: notif });
  })
);

router.put(
  "/read-all",
  protect,
  asyncHandler(async (req, res) => {
    await Notification.updateMany({ user: req.user._id, isRead: false }, { isRead: true });
    res.json({ success: true, message: "All notifications marked as read" });
  })
);

module.exports = router;
