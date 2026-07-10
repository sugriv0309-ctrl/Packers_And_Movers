const express = require("express");
const { getQuotesForBooking, acceptQuote } = require("../controllers/quoteController");
const { protect, authorize } = require("../middleware/authMiddleware");

const router = express.Router();

router.get("/booking/:bookingId", protect, authorize("customer"), getQuotesForBooking);
router.put("/:id/accept", protect, authorize("customer"), acceptQuote);

module.exports = router;
