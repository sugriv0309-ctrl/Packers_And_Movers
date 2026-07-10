const asyncHandler = require("express-async-handler");
const PDFDocument = require("pdfkit");
const Booking = require("../models/Booking");
const Quote = require("../models/Quote");
const Payment = require("../models/Payment");
const User = require("../models/User");
const {
  generateBookingReceipt,
  generateQuotation,
  generateTaxInvoice,
  generateMoneyReceipt,
  generateConsignmentNote,
  generatePackingList,
} = require("../utils/pdfDocuments");

// Loads a booking + populated customer/mover and checks the requester is
// allowed to see it (the owning customer, the assigned mover, or an admin).
async function loadAuthorizedBooking(req, res) {
  const booking = await Booking.findById(req.params.id).populate("assignedMover", "name phone email");
  if (!booking) {
    res.status(404);
    throw new Error("Booking not found");
  }
  const customer = await User.findById(booking.customer);
  const isOwner = booking.customer.toString() === req.user._id.toString();
  const isAssignedMover = booking.assignedMover && booking.assignedMover._id.toString() === req.user._id.toString();
  if (!isOwner && !isAssignedMover && req.user.role !== "admin") {
    res.status(403);
    throw new Error("Not authorized to view documents for this booking");
  }
  return { booking, customer };
}

function streamPdf(res, filename, drawFn) {
  const doc = new PDFDocument({ size: "A4", margin: 40, bufferPages: true });
  res.setHeader("Content-Type", "application/pdf");
  res.setHeader("Content-Disposition", `inline; filename="${filename}"`);
  doc.pipe(res);
  drawFn(doc);
  doc.end();
}

// @desc    Download the booking receipt
// @route   GET /api/documents/booking/:id/receipt
const getBookingReceipt = asyncHandler(async (req, res) => {
  const { booking, customer } = await loadAuthorizedBooking(req, res);
  streamPdf(res, `booking-receipt-${booking._id}.pdf`, (doc) => generateBookingReceipt(doc, { booking, customer }));
});

// @desc    Download a quotation (accepted quote if assigned, else the lowest pending quote, else the estimate)
// @route   GET /api/documents/booking/:id/quotation
const getQuotationDoc = asyncHandler(async (req, res) => {
  const { booking, customer } = await loadAuthorizedBooking(req, res);

  let quote = null;
  if (req.query.quoteId) {
    quote = await Quote.findById(req.query.quoteId);
  } else if (booking.acceptedQuote) {
    quote = await Quote.findById(booking.acceptedQuote);
  } else {
    quote = await Quote.findOne({ booking: booking._id, status: "pending" }).sort("price");
  }

  streamPdf(res, `quotation-${booking._id}.pdf`, (doc) => generateQuotation(doc, { booking, customer, quote }));
});

// @desc    Download the tax invoice (requires a payment record to exist)
// @route   GET /api/documents/booking/:id/invoice
const getTaxInvoiceDoc = asyncHandler(async (req, res) => {
  const { booking, customer } = await loadAuthorizedBooking(req, res);
  const payment = await Payment.findOne({ booking: booking._id }).sort("-createdAt");
  if (!payment) {
    res.status(404);
    throw new Error("No payment has been recorded for this booking yet");
  }
  streamPdf(res, `invoice-${booking._id}.pdf`, (doc) => generateTaxInvoice(doc, { booking, customer, payment }));
});

// @desc    Download the money receipt (requires a payment record to exist)
// @route   GET /api/documents/booking/:id/money-receipt
const getMoneyReceiptDoc = asyncHandler(async (req, res) => {
  const { booking, customer } = await loadAuthorizedBooking(req, res);
  const payment = await Payment.findOne({ booking: booking._id }).sort("-createdAt");
  if (!payment) {
    res.status(404);
    throw new Error("No payment has been recorded for this booking yet");
  }
  streamPdf(res, `money-receipt-${booking._id}.pdf`, (doc) => generateMoneyReceipt(doc, { booking, customer, payment }));
});

// @desc    Download the consignment note
// @route   GET /api/documents/booking/:id/consignment-note
const getConsignmentNoteDoc = asyncHandler(async (req, res) => {
  const { booking, customer } = await loadAuthorizedBooking(req, res);
  streamPdf(res, `consignment-note-${booking._id}.pdf`, (doc) =>
    generateConsignmentNote(doc, { booking, customer, mover: booking.assignedMover })
  );
});

// @desc    Download the packing list
// @route   GET /api/documents/booking/:id/packing-list
const getPackingListDoc = asyncHandler(async (req, res) => {
  const { booking, customer } = await loadAuthorizedBooking(req, res);
  streamPdf(res, `packing-list-${booking._id}.pdf`, (doc) => generatePackingList(doc, { booking, customer }));
});

module.exports = {
  getBookingReceipt,
  getQuotationDoc,
  getTaxInvoiceDoc,
  getMoneyReceiptDoc,
  getConsignmentNoteDoc,
  getPackingListDoc,
};
