const express = require("express");
const { createReview, getMoverReviews } = require("../controllers/reviewController");
const { protect, authorize } = require("../middleware/authMiddleware");

const router = express.Router();

router.post("/", protect, authorize("customer"), createReview);
router.get("/mover/:moverId", getMoverReviews);

module.exports = router;
