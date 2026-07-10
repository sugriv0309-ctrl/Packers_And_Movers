# Packers & Movers API (Node.js + Express + MongoDB)

Full backend for a two-sided (customer + mover) moving/relocation marketplace, plus an admin oversight layer.

## Setup

```bash
cd backend
npm install
cp .env.example .env      # fill in MONGO_URI and JWT_SECRET at minimum
npm run dev                # nodemon, auto-restarts
# or
npm start
```

Requires a running MongoDB instance (local `mongod`, or a free Atlas cluster — just paste the connection string into `MONGO_URI`).

Verified: the server starts, connects to Express middleware correctly, and all routes/validation/error-handling were smoke-tested. Full DB-backed flows (bookings, quotes, etc.) will work once pointed at a real MongoDB instance — that part could not be executed inside this sandbox since it has no internet access to MongoDB Atlas or an installable local mongod.

## Roles
- **customer** — creates move requests, receives quotes, tracks the move, pays, reviews
- **mover** — verifies KYC docs, browses jobs in their service area, submits quotes, updates job status, tracks earnings
- **admin** — created manually (see below), verifies movers, oversees all bookings, views analytics

### Creating the first admin
There's intentionally no public "register as admin" endpoint. After registering a normal user, promote them directly in MongoDB:
```js
db.users.updateOne({ email: "admin@yourcompany.com" }, { $set: { role: "admin" } })
```

## API Reference

### Auth — `/api/auth`
| Method | Route | Access | Description |
|---|---|---|---|
| POST | `/register` | Public | body: `{name, email, phone, password, role}` (role: customer/mover) |
| POST | `/login` | Public | body: `{email, password}` → returns JWT |
| GET | `/me` | Private | current user + mover profile if applicable |
| PUT | `/fcm-token` | Private | save push-notification token |

### Bookings — `/api/bookings`
| Method | Route | Access | Description |
|---|---|---|---|
| POST | `/` | customer | create a move request; returns instant price estimate |
| GET | `/my` | customer | list my bookings |
| GET | `/:id` | owner/assigned mover/admin | booking detail + quotes |
| PUT | `/:id/cancel` | customer | cancel before pickup |
| PUT | `/:id/tracking` | mover | push live lat/lng |
| PUT | `/:id/status` | mover | advance status: packing_in_progress → in_transit → delivered → completed |

### Movers — `/api/movers`
| Method | Route | Access | Description |
|---|---|---|---|
| GET | `/jobs` | mover | open jobs in my service-area cities |
| POST | `/jobs/:bookingId/quote` | mover | submit a price quote |
| GET | `/jobs/active` | mover | jobs currently assigned to me |
| GET | `/jobs/history` | mover | completed jobs + earnings |
| PUT | `/profile` | mover | update company info, vehicles, service areas |
| PUT | `/documents` | mover | submit KYC document URLs for verification |

### Quotes — `/api/quotes`
| Method | Route | Access | Description |
|---|---|---|---|
| GET | `/booking/:bookingId` | customer | all pending quotes for my booking |
| PUT | `/:id/accept` | customer | accept a quote → assigns the mover |

### Payments — `/api/payments`
| Method | Route | Access | Description |
|---|---|---|---|
| POST | `/initiate` | customer | creates a payment record with commission split |
| PUT | `/:id/confirm` | customer | mark paid (wire real gateway confirmation here) |

### Reviews — `/api/reviews`
| Method | Route | Access | Description |
|---|---|---|---|
| POST | `/` | customer | rate a completed booking |
| GET | `/mover/:moverId` | Public | a mover's public reviews |

### Admin — `/api/admin`
| Method | Route | Access | Description |
|---|---|---|---|
| GET | `/movers/pending` | admin | movers awaiting KYC verification |
| PUT | `/movers/:id/verify` | admin | approve/reject a mover |
| GET | `/users?role=` | admin | list users |
| PUT | `/users/:id/status` | admin | activate/deactivate a user |
| GET | `/bookings?status=` | admin | all bookings, any status |
| GET | `/analytics` | admin | platform KPIs (users, bookings, revenue, commission) |

### Notifications — `/api/notifications`
`GET /`, `PUT /:id/read`, `PUT /read-all`

### Uploads — `/api/upload`
`POST /` with `multipart/form-data` field `file` → returns `{ url }`. Wire an S3/Cloudinary adapter in `routes/uploadRoutes.js` before going to production (local disk storage won't survive redeploys).

### Documents — `/api/documents` (printable/downloadable PDFs)
Every route is `GET /booking/:id/<type>`, accessible to the booking's customer, its assigned mover, or an admin. Auth accepts either the normal `Authorization: Bearer <token>` header or a `?token=<jwt>` query param — the latter exists so these can be used as plain download/print links (e.g. opened in a browser tab or an Android `Intent.ACTION_VIEW`) without attaching custom headers.

| Type | Path | Notes |
|---|---|---|
| Booking receipt | `/receipt` | Always available once a booking exists |
| Quotation | `/quotation` | Uses the accepted quote if assigned, else the lowest pending quote, else the raw estimate. Pass `?quoteId=` to render a specific quote |
| Consignment note | `/consignment-note` | Shows assigned mover once one exists |
| Packing list | `/packing-list` | Lists booking inventory items, or a generic line if none were itemized |
| Tax invoice | `/invoice` | 404s until a `Payment` record exists for the booking |
| Money receipt | `/money-receipt` | 404s until a `Payment` record exists for the booking |

Branding (company name, address, GSTIN, support numbers) is pulled from `config/company.js`, which reads `COMPANY_*` env vars — set these to your real registered business details before using these documents commercially. Templates live in `utils/pdfDocuments.js` (built with `pdfkit`); tweak layout there.

## Real-time layer
Socket.IO is mounted alongside the REST API for live tracking:
- client emits `join_booking` with a bookingId to subscribe
- mover app emits `mover_location_update` with `{bookingId, lat, lng}`
- subscribed clients receive `location_update`

The Android app can use this for live map updates instead of polling `/api/bookings/:id`.

## What's stubbed / needs real credentials before production
- **Payment gateway** — `paymentController.js` creates the payment record and commission split; plug Razorpay/Stripe order creation + webhook verification into `initiatePayment`/`confirmPayment`.
- **SMS/OTP verification** — phone numbers are stored but not OTP-verified; add an SMS gateway (Twilio/MSG91) call in a new `/api/auth/send-otp` + `/verify-otp` pair.
- **Push notifications** — `fcmToken` is stored per user; call Firebase Cloud Messaging server-side whenever a `Notification` document is created.
- **Distance-based pricing** — `utils/pricingEngine.js` uses haversine distance as a placeholder; swap in Google Distance Matrix API using `GOOGLE_MAPS_API_KEY` for real road-distance pricing.
- **File storage** — switch multer's disk storage to S3/Cloudinary.
