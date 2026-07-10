package com.packersmovers.app.data.repository

import com.packersmovers.app.data.remote.ApiService
import com.packersmovers.app.data.remote.dto.*
import com.packersmovers.app.data.remote.safeApiCall
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BookingRepository @Inject constructor(private val api: ApiService) {

    suspend fun createBooking(body: CreateBookingRequest) = safeApiCall { api.createBooking(body) }

    suspend fun getMyBookings() = safeApiCall { api.getMyBookings() }

    suspend fun getBookingById(id: String) = safeApiCall { api.getBookingById(id) }

    suspend fun cancelBooking(id: String, reason: String?) =
        safeApiCall { api.cancelBooking(id, CancelBookingRequest(reason)) }

    suspend fun getQuotesForBooking(bookingId: String) = safeApiCall { api.getQuotesForBooking(bookingId) }

    suspend fun acceptQuote(quoteId: String) = safeApiCall { api.acceptQuote(quoteId) }

    suspend fun initiatePayment(bookingId: String, method: String) =
        safeApiCall { api.initiatePayment(InitiatePaymentRequest(bookingId, method)) }

    suspend fun confirmPayment(paymentId: String) = safeApiCall { api.confirmPayment(paymentId, ConfirmPaymentRequest()) }

    suspend fun createReview(bookingId: String, rating: Int, comment: String?) =
        safeApiCall { api.createReview(CreateReviewRequest(bookingId, rating, comment)) }

    suspend fun getNotifications() = safeApiCall { api.getNotifications() }

    suspend fun markAllNotificationsRead() = safeApiCall { api.markAllNotificationsRead() }
}
