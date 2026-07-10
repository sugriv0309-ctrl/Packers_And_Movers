const mongoose = require("mongoose");

const quoteSchema = new mongoose.Schema(
  {
    booking: { type: mongoose.Schema.Types.ObjectId, ref: "Booking", required: true },
    mover: { type: mongoose.Schema.Types.ObjectId, ref: "User", required: true },
    price: { type: Number, required: true },
    vehicleType: { type: String },
    estimatedDurationHours: { type: Number },
    notes: { type: String },
    status: {
      type: String,
      enum: ["pending", "accepted", "rejected", "withdrawn"],
      default: "pending",
    },
  },
  { timestamps: true }
);

quoteSchema.index({ booking: 1, mover: 1 }, { unique: true });

module.exports = mongoose.model("Quote", quoteSchema);
