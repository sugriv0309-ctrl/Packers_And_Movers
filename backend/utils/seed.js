/**
 * Seeds the database with a demo admin, a couple of verified movers, and a
 * customer, so the API and Android app have something to log in with
 * immediately after setup.
 *
 * Usage:  npm run seed   (reads MONGO_URI from .env, same as the server)
 */
require("dotenv").config();
const mongoose = require("mongoose");
const connectDB = require("../config/db");
const User = require("../models/User");
const MoverProfile = require("../models/MoverProfile");

const demoUsers = [
  {
    name: "Admin",
    email: "admin@packersmovers.test",
    phone: "9000000001",
    password: "admin123",
    role: "admin",
  },
  {
    name: "Rahul Sharma",
    email: "customer@packersmovers.test",
    phone: "9000000002",
    password: "customer123",
    role: "customer",
    address: { line1: "12 MG Road", city: "Lucknow", state: "Uttar Pradesh", pincode: "226001" },
  },
  {
    name: "Speedy Movers Pvt Ltd",
    email: "mover1@packersmovers.test",
    phone: "9000000003",
    password: "mover123",
    role: "mover",
  },
  {
    name: "CityShift Logistics",
    email: "mover2@packersmovers.test",
    phone: "9000000004",
    password: "mover123",
    role: "mover",
  },
];

const moverProfiles = {
  "mover1@packersmovers.test": {
    companyName: "Speedy Movers Pvt Ltd",
    gstNumber: "09ABCDE1234F1Z5",
    yearsInBusiness: 6,
    vehicles: [{ type: "truck_17ft", registrationNumber: "UP32AB1234", capacityTons: 5 }],
    serviceAreas: [{ city: "Lucknow", state: "Uttar Pradesh", pincode: "226001" }],
    verification: { status: "verified", verifiedAt: new Date() },
    ratingAverage: 4.6,
    ratingCount: 132,
  },
  "mover2@packersmovers.test": {
    companyName: "CityShift Logistics",
    gstNumber: "09XYZAB5678K1Z9",
    yearsInBusiness: 3,
    vehicles: [{ type: "truck_14ft", registrationNumber: "UP32CD5678", capacityTons: 3.5 }],
    serviceAreas: [{ city: "Lucknow", state: "Uttar Pradesh", pincode: "226001" }],
    verification: { status: "verified", verifiedAt: new Date() },
    ratingAverage: 4.3,
    ratingCount: 58,
  },
};

async function seed() {
  await connectDB();
  console.log("Clearing existing demo data...");
  await User.deleteMany({ email: { $in: demoUsers.map((u) => u.email) } });

  for (const u of demoUsers) {
    const user = await User.create(u);
    console.log(`Created ${user.role}: ${user.email} / password: ${u.password}`);

    if (user.role === "mover" && moverProfiles[user.email]) {
      await MoverProfile.create({ user: user._id, ...moverProfiles[user.email] });
      console.log(`  -> mover profile created & verified`);
    }
  }

  console.log("\nSeed complete. Log in with any of the accounts above.");
  await mongoose.connection.close();
  process.exit(0);
}

seed().catch((err) => {
  console.error("Seed failed:", err);
  process.exit(1);
});
