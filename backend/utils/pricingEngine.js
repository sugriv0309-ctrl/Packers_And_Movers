// Simple, transparent estimator so the customer sees a ballpark price
// before movers submit their own competing quotes.
// Real-world distance can be plugged in later via Google Distance Matrix API
// (GOOGLE_MAPS_API_KEY is already reserved in .env for this).

const BASE_PRICE_BY_HOME_SIZE = {
  few_items: 1500,
  "1_rk": 3000,
  "1_bhk": 5000,
  "2_bhk": 8000,
  "3_bhk": 12000,
  "4_bhk_plus": 18000,
  office: 15000,
};

const PACKING_MULTIPLIER = {
  basic_loading: 1,
  full_packing: 1.35,
  packing_and_unpacking: 1.6,
};

const FLOOR_CHARGE_PER_FLOOR_NO_LIFT = 300;

function estimateDistanceKm(pickup, drop) {
  // Fallback haversine estimate when lat/lng are available; otherwise a flat default.
  if (
    typeof pickup.lat === "number" &&
    typeof pickup.lng === "number" &&
    typeof drop.lat === "number" &&
    typeof drop.lng === "number"
  ) {
    const R = 6371;
    const dLat = ((drop.lat - pickup.lat) * Math.PI) / 180;
    const dLng = ((drop.lng - pickup.lng) * Math.PI) / 180;
    const a =
      Math.sin(dLat / 2) ** 2 +
      Math.cos((pickup.lat * Math.PI) / 180) *
        Math.cos((drop.lat * Math.PI) / 180) *
        Math.sin(dLng / 2) ** 2;
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return R * c;
  }
  return pickup.city === drop.city ? 15 : 300; // rough default: intra-city vs inter-city
}

function calculateEstimate(booking) {
  const base = BASE_PRICE_BY_HOME_SIZE[booking.homeSize] || 5000;
  const packingMultiplier = PACKING_MULTIPLIER[booking.packingType] || 1;

  const distanceKm = estimateDistanceKm(booking.pickupAddress, booking.dropAddress);
  const distanceCharge = distanceKm * 12; // ₹12/km approx

  const pickupFloorCharge = booking.pickupAddress.hasLift
    ? 0
    : (booking.pickupAddress.floor || 0) * FLOOR_CHARGE_PER_FLOOR_NO_LIFT;
  const dropFloorCharge = booking.dropAddress.hasLift
    ? 0
    : (booking.dropAddress.floor || 0) * FLOOR_CHARGE_PER_FLOOR_NO_LIFT;

  let total = base * packingMultiplier + distanceCharge + pickupFloorCharge + dropFloorCharge;

  if (booking.additionalServices?.insurance) total += total * 0.02;
  if (booking.additionalServices?.vehicleTransport) total += 3500;
  if (booking.additionalServices?.warehouseStorage) total += 2000;

  return Math.round(total / 10) * 10; // round to nearest 10
}

module.exports = { calculateEstimate, estimateDistanceKm };
