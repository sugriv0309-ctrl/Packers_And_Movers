const company = require("../config/company");
const { amountToWords } = require("./numberToWords");

// ---------- small formatting helpers ----------

function formatDate(d) {
  if (!d) return "-";
  const date = new Date(d);
  const dd = String(date.getDate()).padStart(2, "0");
  const mm = String(date.getMonth() + 1).padStart(2, "0");
  const yyyy = date.getFullYear();
  return `${dd}/${mm}/${yyyy}`;
}

function rupees(n) {
  const value = Math.round(Number(n) || 0);
  return `Rs. ${value.toLocaleString("en-IN")}`;
}

/** Short, stable, human-friendly reference derived from a Mongo ObjectId. */
function shortRef(prefix, id) {
  const hex = id ? id.toString().slice(-6).toUpperCase() : "000000";
  return `${prefix}-${hex}`;
}

function addressLine(addr) {
  if (!addr) return "-";
  return [addr.line1, addr.city, addr.state, addr.pincode].filter(Boolean).join(", ");
}

const PAGE_MARGIN = 40;
const PAGE_WIDTH = 595.28; // A4 points
const CONTENT_WIDTH = PAGE_WIDTH - PAGE_MARGIN * 2;

// ---------- shared header / footer ----------

function drawHeader(doc, title, meta = []) {
  doc.rect(PAGE_MARGIN, PAGE_MARGIN, CONTENT_WIDTH, 2).fill("#B05A22");
  doc.moveDown(0.3);

  doc
    .fillColor("#B05A22")
    .fontSize(20)
    .font("Helvetica-Bold")
    .text(company.name, PAGE_MARGIN, PAGE_MARGIN + 10);

  doc
    .fillColor("#444")
    .fontSize(9)
    .font("Helvetica")
    .text(company.tagline, PAGE_MARGIN, doc.y + 2)
    .text(company.addressLine1, PAGE_MARGIN)
    .text(company.addressLine2, PAGE_MARGIN)
    .text(`Email: ${company.email}  |  Web: ${company.website}`, PAGE_MARGIN)
    .text(`Support: ${company.supportPhones.join(", ")}  |  GSTIN: ${company.gstin}`, PAGE_MARGIN);

  // Title bar
  doc.moveDown(0.6);
  const titleY = doc.y;
  doc.rect(PAGE_MARGIN, titleY, CONTENT_WIDTH, 22).fill("#1B1B1B");
  doc
    .fillColor("#fff")
    .fontSize(12)
    .font("Helvetica-Bold")
    .text(title.toUpperCase(), PAGE_MARGIN, titleY + 6, { width: CONTENT_WIDTH, align: "center" });

  doc.moveDown(1.4);

  // Meta fields (e.g. Ref No / Date) right-aligned, two per line
  if (meta.length) {
    const metaY = doc.y;
    doc.fillColor("#000").fontSize(9).font("Helvetica");
    meta.forEach((line, i) => {
      doc.text(line, PAGE_MARGIN, metaY + i * 14, { width: CONTENT_WIDTH, align: "right" });
    });
    doc.moveDown(meta.length * 0.6 + 0.4);
  }
}

function drawFooter(doc, notes) {
  doc.moveDown(1.2);
  const y = doc.y;
  doc.moveTo(PAGE_MARGIN, y).lineTo(PAGE_MARGIN + CONTENT_WIDTH, y).strokeColor("#ccc").stroke();
  doc.moveDown(0.4);
  doc.fontSize(7).fillColor("#666").font("Helvetica");
  notes.forEach((n) => {
    doc.text(`• ${n}`, PAGE_MARGIN, doc.y, { width: CONTENT_WIDTH });
  });
}

const DEFAULT_TERMS = [
  "Booking amount is non-refundable. Rates quoted are based on current prevailing rates; final charges may vary based on actual load.",
  "Goods are moved at owner's risk unless transit insurance has been purchased separately.",
  "All disputes are subject to the jurisdiction of the courts in the company's registered city only.",
  `Payment in favour of ${company.name}. Carrying liquor, gas cylinders, acid, or any prohibited liquid is strictly not allowed.`,
];

// ---------- simple table renderer ----------

/**
 * Draws a bordered table starting at the current doc.y.
 * columns: [{ header, width, align }]
 * rows: array of arrays of cell strings (same length as columns)
 */
function drawTable(doc, columns, rows, opts = {}) {
  const startX = PAGE_MARGIN;
  let y = doc.y;
  const rowHeight = opts.rowHeight || 20;
  const headerHeight = opts.headerHeight || 20;

  // Header
  doc.font("Helvetica-Bold").fontSize(8.5).fillColor("#fff");
  doc.rect(startX, y, CONTENT_WIDTH, headerHeight).fill("#3A6659");
  let x = startX;
  columns.forEach((col) => {
    doc.fillColor("#fff").text(col.header, x + 4, y + 6, { width: col.width - 8, align: col.align || "left" });
    x += col.width;
  });
  y += headerHeight;

  // Rows
  doc.font("Helvetica").fontSize(8.5);
  rows.forEach((row, idx) => {
    const bg = idx % 2 === 0 ? "#FAF8F6" : "#FFFFFF";
    doc.rect(startX, y, CONTENT_WIDTH, rowHeight).fill(bg);
    x = startX;
    row.forEach((cell, i) => {
      doc.fillColor("#000").text(String(cell ?? "-"), x + 4, y + 6, {
        width: columns[i].width - 8,
        align: columns[i].align || "left",
      });
      x += columns[i].width;
    });
    y += rowHeight;
  });

  // Outer + column borders
  doc.strokeColor("#ddd").lineWidth(0.5);
  doc.rect(startX, doc.y, CONTENT_WIDTH, y - doc.y).stroke();
  x = startX;
  columns.forEach((col) => {
    doc.moveTo(x, doc.y).lineTo(x, y).stroke();
    x += col.width;
  });
  doc.moveTo(x, doc.y).lineTo(x, y).stroke();

  doc.y = y + 10;
}

function keyValueBlock(doc, pairs, colWidth = CONTENT_WIDTH / 2) {
  const startY = doc.y;
  let leftY = startY;
  let rightY = startY;
  pairs.forEach(([label, value], i) => {
    const isLeft = i % 2 === 0;
    const x = isLeft ? PAGE_MARGIN : PAGE_MARGIN + colWidth;
    const y = isLeft ? leftY : rightY;
    doc.font("Helvetica-Bold").fontSize(9).fillColor("#444").text(`${label}:`, x, y, { continued: true });
    doc.font("Helvetica").fillColor("#000").text(` ${value}`, { width: colWidth - 10 });
    if (isLeft) leftY = doc.y + 4;
    else rightY = doc.y + 4;
  });
  doc.y = Math.max(leftY, rightY) + 4;
}

// ================= Document generators =================
// Each function assumes `doc` (a PDFDocument already piped to a response) and
// draws one full page, ending with doc.end() left to the caller.

function generateBookingReceipt(doc, { booking, customer }) {
  const ref = shortRef("BR", booking._id);
  drawHeader(doc, "Booking Receipt", [`Receipt No: ${ref}`, `Date: ${formatDate(booking.createdAt)}`]);

  keyValueBlock(doc, [
    ["Customer", customer.name],
    ["Mobile", customer.phone],
    ["Shifting Date", formatDate(booking.moveDate)],
    ["Home Size", (booking.homeSize || "-").replace(/_/g, " ")],
  ]);
  doc.moveDown(0.3);
  keyValueBlock(doc, [
    ["From", addressLine(booking.pickupAddress)],
    ["To", addressLine(booking.dropAddress)],
  ], CONTENT_WIDTH); // full-width rows since addresses are long

  doc.moveDown(0.6);
  drawTable(
    doc,
    [
      { header: "Description", width: CONTENT_WIDTH * 0.7 },
      { header: "Amount", width: CONTENT_WIDTH * 0.3, align: "right" },
    ],
    [
      ["Estimated total charges", rupees(booking.estimatedPrice)],
      ["Final agreed price (once a mover is assigned)", booking.finalPrice ? rupees(booking.finalPrice) : "Pending"],
    ]
  );

  doc.moveDown(1);
  doc.font("Helvetica-Bold").fontSize(9).text("Status: ", { continued: true }).font("Helvetica").text(booking.status.replace(/_/g, " "));

  drawFooter(doc, DEFAULT_TERMS);
}

function generateQuotation(doc, { booking, customer, quote }) {
  const ref = shortRef("QT", quote ? quote._id : booking._id);
  drawHeader(doc, "Quotation", [`Quotation No: ${ref}`, `Date: ${formatDate(quote ? quote.createdAt : booking.createdAt)}`]);

  keyValueBlock(doc, [
    ["To", customer.name],
    ["Mobile", customer.phone],
    ["From", booking.pickupAddress.city],
    ["To (city)", booking.dropAddress.city],
  ]);

  doc.moveDown(0.5);
  doc.font("Helvetica").fontSize(9).fillColor("#000").text(
    "Dear Customer, we are pleased to offer our services to relocate your goods as per your requirement. Our best rates with quality service are detailed below."
  );
  doc.moveDown(0.6);

  const price = quote ? quote.price : booking.estimatedPrice;
  const rows = [
    ["Packing charges", booking.packingType !== "basic_loading" ? "Included" : "Not included"],
    ["Transportation charges" + (quote?.vehicleType ? ` (${quote.vehicleType})` : ""), rupees(price * 0.75)],
    ["Loading charges (ground floor / by lift)", "Included"],
    ["Unloading charges (ground floor / by lift)", "Included"],
    ["Transit insurance", booking.additionalServices?.insurance ? "Included" : "Not opted"],
    ["Vehicle transport add-on", booking.additionalServices?.vehicleTransport ? "Included" : "Not opted"],
    ["Warehouse storage add-on", booking.additionalServices?.warehouseStorage ? "Included" : "Not opted"],
    ["Service charges", rupees(price * 0.25)],
  ];
  drawTable(
    doc,
    [
      { header: "Description of goods & services", width: CONTENT_WIDTH * 0.7 },
      { header: "Amount", width: CONTENT_WIDTH * 0.3, align: "right" },
    ],
    rows
  );

  doc.font("Helvetica-Bold").fontSize(10).text(`Grand Total: ${rupees(price)}`, { align: "right" });
  doc.font("Helvetica").fontSize(9).fillColor("#444").text(`In words: ${amountToWords(price)}`, { align: "right" });

  drawFooter(doc, [
    "20% advance payment is required to confirm the booking; balance on completion of loading.",
    ...DEFAULT_TERMS,
  ]);
}

function generateTaxInvoice(doc, { booking, customer, payment }) {
  const ref = shortRef("INV", payment._id);
  drawHeader(doc, "Tax Invoice", [`Invoice No: ${ref}`, `Date: ${formatDate(payment.createdAt)}`]);

  keyValueBlock(doc, [
    ["Billed To", customer.name],
    ["Mobile", customer.phone],
    ["From", booking.pickupAddress.city],
    ["To", booking.dropAddress.city],
  ]);
  doc.moveDown(0.5);

  const base = payment.amount;
  const gstRate = 0; // GST not levied on GTA services under RCM in most cases; kept as a visible line for transparency
  const gstAmount = Math.round(base * gstRate);
  drawTable(
    doc,
    [
      { header: "Particulars", width: CONTENT_WIDTH * 0.7 },
      { header: "Amount", width: CONTENT_WIDTH * 0.3, align: "right" },
    ],
    [
      ["Transportation & moving charges", rupees(base)],
      ["Service (St.) charges", rupees(0)],
    ]
  );

  doc.font("Helvetica").fontSize(9).text(`Total before GST: ${rupees(base)}`, { align: "right" });
  doc.text(`CGST + SGST: ${rupees(gstAmount)}`, { align: "right" });
  doc.font("Helvetica-Bold").fontSize(11).text(`Grand Total: ${rupees(base + gstAmount)}`, { align: "right" });
  doc.font("Helvetica").fontSize(9).fillColor("#444").text(`In words: ${amountToWords(base + gstAmount)}`, { align: "right" });

  doc.moveDown(1);
  doc.fillColor("#000").font("Helvetica-Bold").fontSize(9).text("Payment status: ", { continued: true }).font("Helvetica").text(payment.status.toUpperCase());

  drawFooter(doc, [
    "Interest will be charged @ 24% per annum if payment is not made within 15 days.",
    ...DEFAULT_TERMS,
  ]);
}

function generateMoneyReceipt(doc, { booking, customer, payment }) {
  const ref = shortRef("RCT", payment._id);
  drawHeader(doc, "Money Receipt", [`Receipt No: ${ref}`, `Date: ${formatDate(payment.paidAt || payment.createdAt)}`]);

  keyValueBlock(doc, [
    ["Received From", customer.name],
    ["Mobile", customer.phone],
    ["From", booking.pickupAddress.city],
    ["To", booking.dropAddress.city],
  ]);

  doc.moveDown(0.5);
  doc.font("Helvetica-Bold").fontSize(9).text("A sum of Rupees (in words): ", { continued: true });
  doc.font("Helvetica").text(amountToWords(payment.amount));
  doc.moveDown(0.3);
  keyValueBlock(doc, [
    ["By", payment.method.toUpperCase()],
    ["Towards", "Packers & Movers service"],
  ]);

  doc.moveDown(1);
  doc.rect(PAGE_MARGIN, doc.y, 160, 40).stroke();
  doc.font("Helvetica-Bold").fontSize(14).text(rupees(payment.amount), PAGE_MARGIN + 10, doc.y - 32);

  drawFooter(doc, DEFAULT_TERMS);
}

function generateConsignmentNote(doc, { booking, customer, mover }) {
  const ref = shortRef("CN", booking._id);
  drawHeader(doc, "Consignment Note", [`CN No: ${ref}`, `Date: ${formatDate(booking.createdAt)}`]);

  keyValueBlock(doc, [
    ["Consignor", customer.name],
    ["Consignee", customer.name],
  ]);
  doc.moveDown(0.3);
  keyValueBlock(doc, [
    ["From", addressLine(booking.pickupAddress)],
    ["To", addressLine(booking.dropAddress)],
  ], CONTENT_WIDTH);

  doc.moveDown(0.4);
  keyValueBlock(doc, [
    ["Mover / Transporter", mover ? mover.name : "Not yet assigned"],
    ["Mover contact", mover ? mover.phone : "-"],
  ]);

  doc.moveDown(0.6);
  drawTable(
    doc,
    [
      { header: "Description (said to contain)", width: CONTENT_WIDTH * 0.4 },
      { header: "Method of Packing", width: CONTENT_WIDTH * 0.2 },
      { header: "Weight", width: CONTENT_WIDTH * 0.15, align: "center" },
      { header: "Amount", width: CONTENT_WIDTH * 0.25, align: "right" },
    ],
    [
      [
        "Old & used household items — not for sale, only transfer",
        booking.packingType.replace(/_/g, " "),
        "P.T.L (fixed)",
        booking.finalPrice ? rupees(booking.finalPrice) : rupees(booking.estimatedPrice),
      ],
    ],
    { rowHeight: 28 }
  );

  doc.moveDown(0.4);
  doc.fontSize(9).font("Helvetica").text("Remarks: Goods carried at owner's risk unless separately insured. Consignment not for sale.");

  doc.moveDown(1.2);
  doc.text("Signature of the Consignor: ______________________", PAGE_MARGIN, doc.y);
  doc.text("Signature of the Supervisor: ______________________", PAGE_MARGIN, doc.y + 20);

  drawFooter(doc, [
    "This consignment will not be diverted, re-routed, or re-booked without written permission.",
    "The carrier is exempted from loss or damage through accident, pilferage, fire, or natural hazard, unless goods are insured under carrier's risk.",
    ...DEFAULT_TERMS,
  ]);
}

function generatePackingList(doc, { booking, customer }) {
  const ref = shortRef("PL", booking._id);
  drawHeader(doc, "Packing List", [`GC No: ${ref}`, `Date: ${formatDate(booking.createdAt)}`]);

  keyValueBlock(doc, [
    ["From Address", addressLine(booking.pickupAddress)],
    ["Mobile", customer.phone],
  ], CONTENT_WIDTH);
  doc.moveDown(0.2);
  keyValueBlock(doc, [
    ["Destination Address", addressLine(booking.dropAddress)],
    ["Mobile", customer.phone],
  ], CONTENT_WIDTH);

  doc.moveDown(0.6);

  const items = booking.inventory && booking.inventory.length
    ? booking.inventory
    : [{ itemName: "General household goods", quantity: 1, needsPacking: false, needsDisassembly: false }];

  const rows = items.map((item, i) => [
    i + 1,
    item.itemName,
    item.quantity,
    [item.needsPacking && "Packing", item.needsDisassembly && "Disassembly"].filter(Boolean).join(" + ") || "Move only",
  ]);

  drawTable(
    doc,
    [
      { header: "Sl. No.", width: CONTENT_WIDTH * 0.1, align: "center" },
      { header: "Particulars", width: CONTENT_WIDTH * 0.5 },
      { header: "Qty", width: CONTENT_WIDTH * 0.15, align: "center" },
      { header: "Handling", width: CONTENT_WIDTH * 0.25 },
    ],
    rows
  );

  doc.moveDown(1);
  doc.fontSize(9).text(
    "I have read this list carefully and I agree with the number of packages and condition noted above.",
    PAGE_MARGIN
  );
  doc.moveDown(1);
  doc.text("Signature of Consignor: ______________________", PAGE_MARGIN, doc.y);
  doc.text("Signature of Supervisor: ______________________", PAGE_MARGIN, doc.y + 20);

  drawFooter(doc, DEFAULT_TERMS);
}

module.exports = {
  generateBookingReceipt,
  generateQuotation,
  generateTaxInvoice,
  generateMoneyReceipt,
  generateConsignmentNote,
  generatePackingList,
  shortRef,
};
