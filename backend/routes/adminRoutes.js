const express = require("express");
const {
  getPendingMovers,
  verifyMover,
  getAllUsers,
  toggleUserStatus,
  getAllBookings,
  getAnalytics,
} = require("../controllers/adminController");
const { protect, authorize } = require("../middleware/authMiddleware");

const router = express.Router();

router.use(protect, authorize("admin"));

router.get("/movers/pending", getPendingMovers);
router.put("/movers/:id/verify", verifyMover);
router.get("/users", getAllUsers);
router.put("/users/:id/status", toggleUserStatus);
router.get("/bookings", getAllBookings);
router.get("/analytics", getAnalytics);

module.exports = router;
