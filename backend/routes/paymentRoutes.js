const express = require("express");
const { initiatePayment, confirmPayment } = require("../controllers/paymentController");
const { protect, authorize } = require("../middleware/authMiddleware");

const router = express.Router();

router.post("/initiate", protect, authorize("customer"), initiatePayment);
router.put("/:id/confirm", protect, authorize("customer"), confirmPayment);

module.exports = router;
