const express = require("express");
const {
  createBooking,
  getMyBookings,
  getBookingById,
  cancelBooking,
  updateTracking,
  updateBookingStatus,
} = require("../controllers/bookingController");
const { protect, authorize } = require("../middleware/authMiddleware");

const router = express.Router();

router.post("/", protect, authorize("customer"), createBooking);
router.get("/my", protect, authorize("customer"), getMyBookings);
router.get("/:id", protect, getBookingById);
router.put("/:id/cancel", protect, authorize("customer"), cancelBooking);
router.put("/:id/tracking", protect, authorize("mover"), updateTracking);
router.put("/:id/status", protect, authorize("mover"), updateBookingStatus);

module.exports = router;
