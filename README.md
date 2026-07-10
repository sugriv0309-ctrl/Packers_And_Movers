# MoveEasy — Packers & Movers Platform

A full two-sided marketplace: customers request a move, verified movers submit competing quotes, and admins oversee the whole platform.

```
packers-movers/
├── backend/         Node.js + Express + MongoDB REST API (all 3 roles)
├── android/          Android app (Kotlin + Jetpack Compose) — customer & mover, role-aware
└── admin-panel/       Web dashboard (plain HTML/JS) for admins
```

## 1. Backend — start this first

```bash
cd backend
npm install
cp .env.example .env      # set MONGO_URI + JWT_SECRET
npm run seed               # creates demo admin/customer/mover accounts
npm run dev
```
Full API reference, roles, and status-flow docs are in `backend/README.md`.

Demo logins after seeding:
| Role | Email | Password |
|---|---|---|
| Admin | admin@packersmovers.test | admin123 |
| Customer | customer@packersmovers.test | customer123 |
| Mover (verified) | mover1@packersmovers.test | mover123 |

## 2. Android app (customer + mover)

Open `android/` in Android Studio (Hedgehog or newer). It's a single app — the UI switches between the Customer flow (request move → compare quotes → track → pay → review) and the Mover flow (browse jobs → quote → update status → earnings) based on the logged-in account's role.

- `app/build.gradle.kts` → `BASE_URL` defaults to `http://10.0.2.2:5000/`, which reaches a backend running on your host machine's `localhost:5000` **from the Android emulator**. Change it to your deployed API URL for a real device or production build.
- Architecture: MVVM with Hilt DI, Retrofit + Gson, DataStore for session/JWT persistence. `data/remote/ApiService.kt` mirrors the backend routes 1:1.
- The launcher icon at `app/src/main/res/drawable/ic_launcher.xml` is a placeholder vector — regenerate proper adaptive icons via Android Studio's Image Asset tool before shipping.
- Live map rendering (Google Maps Compose) and Socket.IO real-time tracking dependencies are already wired into `build.gradle.kts`; the tracking screen currently shows raw lat/lng and is a ready integration point for an actual `GoogleMap` composable once you add your Maps API key to the manifest.

## 3. Admin panel

Just open `admin-panel/index.html` in a browser (or serve it with any static file server). Edit `admin-panel/config.js` to point `API_BASE_URL` at your backend, then log in with the seeded admin account. Covers: platform analytics, mover KYC verification/approval, user activation, and booking oversight — including one-click download links for every booking's printable documents.

## 4. Printable documents (receipts, quotations, invoices, etc.)

The backend generates six standard packers-and-movers documents as PDFs, on demand, from live booking data — no separate design tool needed:

- Booking receipt
- Quotation
- Consignment note
- Packing list
- Tax invoice (once a payment exists)
- Money receipt (once a payment exists)

They're available via `GET /api/documents/booking/:id/<type>` (see `backend/README.md` for the full list), shown as download links in the admin panel's Bookings table, and wired into the Android app — a "Documents" row on the customer's booking detail screen, and consignment note / packing list links on the mover's active-job cards. Company name, address, GSTIN, and support numbers are configurable via `COMPANY_*` env vars in `backend/.env` — set these to your real business details before using these commercially.

## What's stubbed vs. production-ready

- **Ready to run**: auth, bookings, quoting, mover assignment, status flow, notifications, reviews, admin oversight — all backed by real MongoDB schemas and validated Express routes.
- **Stubbed, with a clear integration point**: payment gateway (Razorpay keys reserved in `.env`, `paymentController.js` marks payments as "paid" directly — swap in real gateway webhooks), SMS/OTP, push notifications (FCM token storage exists, sending doesn't), and real distance calculation (currently a haversine/flat estimate — `GOOGLE_MAPS_API_KEY` is reserved for wiring in Distance Matrix).
