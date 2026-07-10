const express = require("express");
const {
  getAvailableJobs,
  submitQuote,
  getActiveJobs,
  getJobHistory,
  updateMoverProfile,
  updateDocuments,
} = require("../controllers/moverController");
const { protect, authorize } = require("../middleware/authMiddleware");

const router = express.Router();

router.use(protect, authorize("mover"));

router.get("/jobs", getAvailableJobs);
router.post("/jobs/:bookingId/quote", submitQuote);
router.get("/jobs/active", getActiveJobs);
router.get("/jobs/history", getJobHistory);
router.put("/profile", updateMoverProfile);
router.put("/documents", updateDocuments);

module.exports = router;
