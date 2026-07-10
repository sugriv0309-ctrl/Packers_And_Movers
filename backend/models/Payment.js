const mongoose = require("mongoose");

const paymentSchema = new mongoose.Schema(
  {
    booking: { type: mongoose.Schema.Types.ObjectId, ref: "Booking", required: true },
    customer: { type: mongoose.Schema.Types.ObjectId, ref: "User", required: true },
    mover: { type: mongoose.Schema.Types.ObjectId, ref: "User", required: true },

    amount: { type: Number, required: true },
    commissionPercent: { type: Number, default: 10 },
    commissionAmount: { type: Number, default: 0 },
    moverPayout: { type: Number, default: 0 },

    method: { type: String, enum: ["cash", "upi", "card", "netbanking", "wallet"], default: "cash" },
    gatewayOrderId: { type: String },
    gatewayPaymentId: { type: String },

    status: { type: String, enum: ["pending", "paid", "failed", "refunded"], default: "pending" },
    paidAt: { type: Date },
  },
  { timestamps: true }
);

module.exports = mongoose.model("Payment", paymentSchema);
