// Branding used on generated documents (receipts, quotations, invoices, etc).
// Override every field via .env so your real registered business details are
// used instead of these generic placeholders.
module.exports = {
  name: process.env.COMPANY_NAME || "MoveEasy Packers and Movers",
  tagline: process.env.COMPANY_TAGLINE || "A Complete Relocation Solution",
  addressLine1: process.env.COMPANY_ADDRESS_LINE1 || "Regd. Office: Suite 4B, Business Tower",
  addressLine2: process.env.COMPANY_ADDRESS_LINE2 || "Sector 12, Your City, Your State 000000",
  email: process.env.COMPANY_EMAIL || "support@moveeasy.example",
  website: process.env.COMPANY_WEBSITE || "www.moveeasy.example",
  supportPhones: (process.env.COMPANY_SUPPORT_PHONES || "9999999999,9888888888").split(","),
  gstin: process.env.COMPANY_GSTIN || "00AAAAA0000A0Z0",
};
