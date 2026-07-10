package com.packersmovers.app.data.remote.dto

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

data class AddressInput(
    val line1: String,
    val city: String,
    val state: String? = null,
    val pincode: String? = null,
    val floor: Int = 0,
    val hasLift: Boolean = false,
    val lat: Double? = null,
    val lng: Double? = null
)

data class InventoryItemInput(
    val itemName: String,
    val quantity: Int = 1,
    val needsPacking: Boolean = false,
    val needsDisassembly: Boolean = false
)

data class AdditionalServicesInput(
    val insurance: Boolean = false,
    val vehicleTransport: Boolean = false,
    val warehouseStorage: Boolean = false
)

data class CreateBookingRequest(
    val pickupAddress: AddressInput,
    val dropAddress: AddressInput,
    val moveDate: String, // ISO-8601, e.g. 2026-08-15T00:00:00.000Z
    val homeSize: String, // few_items | 1_rk | 1_bhk | 2_bhk | 3_bhk | 4_bhk_plus | office
    val packingType: String = "basic_loading", // basic_loading | full_packing | packing_and_unpacking
    val inventory: List<InventoryItemInput> = emptyList(),
    val additionalServices: AdditionalServicesInput = AdditionalServicesInput()
)

data class Booking(
    @SerializedName("_id") val id: String,
    // The API returns this as either a raw ObjectId string (list/create endpoints) or a
    // populated {name, phone, email} object (detail/admin endpoints). JsonElement lets Gson
    // parse either shape without crashing; use the helper extensions below to read it safely.
    val customer: JsonElement?,
    val assignedMover: UserDto?,
    val pickupAddress: AddressInput,
    val dropAddress: AddressInput,
    val moveDate: String,
    val homeSize: String,
    val packingType: String,
    val inventory: List<InventoryItemInput>?,
    val additionalServices: AdditionalServicesInput?,
    val estimatedPrice: Double,
    val finalPrice: Double,
    val status: String,
    val statusHistory: List<StatusHistoryEntry>?,
    val liveTracking: LiveTracking?,
    val createdAt: String?
)

data class StatusHistoryEntry(
    val status: String,
    val note: String?,
    val at: String?
)

data class LiveTracking(
    val lat: Double?,
    val lng: Double?,
    val updatedAt: String?
)

/** Returns the customer's Mongo id whether [Booking.customer] arrived as a raw string or a populated object. */
fun Booking.customerId(): String? = customer?.let {
    when {
        it.isJsonPrimitive -> it.asString
        it.isJsonObject -> it.asJsonObject.get("_id")?.asString
        else -> null
    }
}

/** Returns the customer's display name if the API populated it (null on list endpoints that only send an id). */
fun Booking.customerName(): String? = customer?.takeIf { it.isJsonObject }?.asJsonObject?.get("name")?.asString

/** Returns the customer's phone if the API populated it. */
fun Booking.customerPhone(): String? = customer?.takeIf { it.isJsonObject }?.asJsonObject?.get("phone")?.asString

data class BookingResponse(val success: Boolean, val data: Booking?)
data class BookingListResponse(val success: Boolean, val count: Int, val data: List<Booking>)

data class BookingDetailData(val booking: Booking, val quotes: List<Quote>)
data class BookingDetailResponse(val success: Boolean, val data: BookingDetailData?)

data class CancelBookingRequest(val reason: String? = null)
data class TrackingUpdateRequest(val lat: Double, val lng: Double)
data class StatusUpdateRequest(val status: String, val note: String? = null)

// ---- Quotes ----

data class Quote(
    @SerializedName("_id") val id: String,
    val booking: String,
    val mover: UserDto?,
    val price: Double,
    val vehicleType: String?,
    val estimatedDurationHours: Double?,
    val notes: String?,
    val status: String
)

data class QuoteListResponse(val success: Boolean, val count: Int, val data: List<Quote>)
data class QuoteResponse(val success: Boolean, val data: Quote?)

data class SubmitQuoteRequest(
    val price: Double,
    val vehicleType: String,
    val estimatedDurationHours: Double? = null,
    val notes: String? = null
)

// ---- Reviews ----

data class CreateReviewRequest(
    val bookingId: String,
    val rating: Int,
    val comment: String? = null
)

data class Review(
    @SerializedName("_id") val id: String,
    val booking: String,
    val customer: UserDto?,
    val mover: String,
    val rating: Int,
    val comment: String?,
    val createdAt: String?
)

data class ReviewListResponse(val success: Boolean, val count: Int, val data: List<Review>)
data class ReviewResponse(val success: Boolean, val data: Review?)

// ---- Payments ----

data class InitiatePaymentRequest(val bookingId: String, val method: String = "cash")
data class ConfirmPaymentRequest(val gatewayOrderId: String? = null, val gatewayPaymentId: String? = null)

data class Payment(
    @SerializedName("_id") val id: String,
    val booking: String,
    val amount: Double,
    val commissionPercent: Double,
    val commissionAmount: Double,
    val moverPayout: Double,
    val method: String,
    val status: String
)

data class PaymentResponse(val success: Boolean, val data: Payment?)

// ---- Notifications ----

data class AppNotification(
    @SerializedName("_id") val id: String,
    val title: String,
    val message: String,
    val type: String,
    val relatedBooking: String?,
    val isRead: Boolean,
    val createdAt: String?
)

data class NotificationListResponse(val success: Boolean, val count: Int, val data: List<AppNotification>)
