const express = require("express");
const router = express.Router();
const { protect } = require("../middleware/authMiddleware");
const {
  getBookingReceipt,
  getQuotationDoc,
  getTaxInvoiceDoc,
  getMoneyReceiptDoc,
  getConsignmentNoteDoc,
  getPackingListDoc,
} = require("../controllers/documentController");

// All routes: customer who owns the booking, the assigned mover, or an admin.
// Auth accepts either an Authorization: Bearer header or a ?token= query param
// (see middleware/authMiddleware.js) so these URLs work as plain download links.
router.get("/booking/:id/receipt", protect, getBookingReceipt);
router.get("/booking/:id/quotation", protect, getQuotationDoc);
router.get("/booking/:id/invoice", protect, getTaxInvoiceDoc);
router.get("/booking/:id/money-receipt", protect, getMoneyReceiptDoc);
router.get("/booking/:id/consignment-note", protect, getConsignmentNoteDoc);
router.get("/booking/:id/packing-list", protect, getPackingListDoc);

module.exports = router;
