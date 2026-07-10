const mongoose = require("mongoose");

const bookingSchema = new mongoose.Schema(
  {
    customer: { type: mongoose.Schema.Types.ObjectId, ref: "User", required: true },
    assignedMover: { type: mongoose.Schema.Types.ObjectId, ref: "User", default: null },
    acceptedQuote: { type: mongoose.Schema.Types.ObjectId, ref: "Quote", default: null },

    pickupAddress: {
      line1: { type: String, required: true },
      city: { type: String, required: true },
      state: String,
      pincode: String,
      floor: { type: Number, default: 0 },
      hasLift: { type: Boolean, default: false },
      lat: Number,
      lng: Number,
    },
    dropAddress: {
      line1: { type: String, required: true },
      city: { type: String, required: true },
      state: String,
      pincode: String,
      floor: { type: Number, default: 0 },
      hasLift: { type: Boolean, default: false },
      lat: Number,
      lng: Number,
    },

    moveDate: { type: Date, required: true },
    homeSize: {
      type: String,
      enum: ["1_rk", "1_bhk", "2_bhk", "3_bhk", "4_bhk_plus", "office", "few_items"],
      required: true,
    },
    packingType: {
      type: String,
      enum: ["basic_loading", "full_packing", "packing_and_unpacking"],
      default: "basic_loading",
    },

    inventory: [
      {
        itemName: String,
        quantity: { type: Number, default: 1 },
        needsPacking: { type: Boolean, default: false },
        needsDisassembly: { type: Boolean, default: false },
      },
    ],

    additionalServices: {
      insurance: { type: Boolean, default: false },
      vehicleTransport: { type: Boolean, default: false },
      warehouseStorage: { type: Boolean, default: false },
    },

    estimatedPrice: { type: Number, default: 0 }, // system-generated estimate shown to customer
    finalPrice: { type: Number, default: 0 }, // agreed price from accepted quote

    status: {
      type: String,
      enum: [
        "requested", // customer submitted, awaiting quotes
        "quotes_received",
        "mover_assigned", // customer accepted a quote
        "packing_in_progress",
        "in_transit",
        "delivered",
        "completed", // payment settled + review done
        "cancelled",
      ],
      default: "requested",
    },

    statusHistory: [
      {
        status: String,
        note: String,
        at: { type: Date, default: Date.now },
      },
    ],

    liveTracking: {
      lat: Number,
      lng: Number,
      updatedAt: Date,
    },

    payment: { type: mongoose.Schema.Types.ObjectId, ref: "Payment", default: null },
    review: { type: mongoose.Schema.Types.ObjectId, ref: "Review", default: null },

    cancellation: {
      cancelledBy: { type: String, enum: ["customer", "mover", "admin", null], default: null },
      reason: String,
    },
  },
  { timestamps: true }
);

bookingSchema.index({ customer: 1, status: 1 });
bookingSchema.index({ assignedMover: 1, status: 1 });
bookingSchema.index({ "pickupAddress.city": 1, status: 1 });

module.exports = mongoose.model("Booking", bookingSchema);
