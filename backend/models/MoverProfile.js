const mongoose = require("mongoose");

const moverProfileSchema = new mongoose.Schema(
  {
    user: { type: mongoose.Schema.Types.ObjectId, ref: "User", required: true, unique: true },
    companyName: { type: String, trim: true },
    gstNumber: { type: String, trim: true },
    panNumber: { type: String, trim: true },
    yearsInBusiness: { type: Number, default: 0 },

    vehicles: [
      {
        type: { type: String, enum: ["mini_truck", "tempo", "truck_14ft", "truck_17ft", "truck_20ft", "container"], required: true },
        registrationNumber: String,
        capacityTons: Number,
      },
    ],

    serviceAreas: [
      {
        city: String,
        state: String,
        pincode: String,
      },
    ],

    documents: {
      aadharUrl: String,
      panUrl: String,
      gstCertUrl: String,
      vehicleRcUrl: String,
    },

    verification: {
      status: { type: String, enum: ["pending", "under_review", "verified", "rejected"], default: "pending" },
      remarks: String,
      verifiedAt: Date,
    },

    // For simple nearest-mover matching (city-based; can be upgraded to 2dsphere geo index)
    currentLocation: {
      lat: Number,
      lng: Number,
      updatedAt: Date,
    },

    ratingAverage: { type: Number, default: 0 },
    ratingCount: { type: Number, default: 0 },
    totalJobsCompleted: { type: Number, default: 0 },
    walletBalance: { type: Number, default: 0 }, // earnings after commission
    isAvailable: { type: Boolean, default: true },
  },
  { timestamps: true }
);

module.exports = mongoose.model("MoverProfile", moverProfileSchema);
