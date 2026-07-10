const path = require("path");

// @desc    Upload a single file (image or document), returns a URL to store
// @route   POST /api/upload
// @access  Private
// NOTE: Uses local disk storage for simplicity. Swap the multer storage engine
// in routes/uploadRoutes.js for an S3/Cloudinary adapter in production so files
// survive server restarts/redeploys.
const uploadFile = (req, res) => {
  if (!req.file) {
    res.status(400);
    throw new Error("No file uploaded");
  }
  const fileUrl = `/uploads/${req.file.filename}`;
  res.status(201).json({ success: true, data: { url: fileUrl, filename: req.file.filename } });
};

module.exports = { uploadFile };
