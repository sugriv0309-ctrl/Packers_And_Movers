package com.packersmovers.app.data.remote

import com.packersmovers.app.data.remote.dto.*
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ---- Auth: /api/auth ----
    @POST("api/auth/register")
    suspend fun register(@Body body: RegisterRequest): Response<AuthResponse>

    @POST("api/auth/login")
    suspend fun login(@Body body: LoginRequest): Response<AuthResponse>

    @GET("api/auth/me")
    suspend fun getMe(): Response<MeResponse>

    @PUT("api/auth/fcm-token")
    suspend fun updateFcmToken(@Body body: FcmTokenRequest): Response<ApiMessageResponse>

    // ---- Bookings: /api/bookings (customer-facing) ----
    @POST("api/bookings")
    suspend fun createBooking(@Body body: CreateBookingRequest): Response<BookingResponse>

    @GET("api/bookings/my")
    suspend fun getMyBookings(): Response<BookingListResponse>

    @GET("api/bookings/{id}")
    suspend fun getBookingById(@Path("id") id: String): Response<BookingDetailResponse>

    @PUT("api/bookings/{id}/cancel")
    suspend fun cancelBooking(@Path("id") id: String, @Body body: CancelBookingRequest): Response<BookingResponse>

    @PUT("api/bookings/{id}/tracking")
    suspend fun updateTracking(@Path("id") id: String, @Body body: TrackingUpdateRequest): Response<ApiMessageResponse>

    @PUT("api/bookings/{id}/status")
    suspend fun updateBookingStatus(@Path("id") id: String, @Body body: StatusUpdateRequest): Response<BookingResponse>

    // ---- Movers: /api/movers (mover-facing) ----
    @GET("api/movers/jobs")
    suspend fun getAvailableJobs(): Response<BookingListResponse>

    @POST("api/movers/jobs/{bookingId}/quote")
    suspend fun submitQuote(@Path("bookingId") bookingId: String, @Body body: SubmitQuoteRequest): Response<QuoteResponse>

    @GET("api/movers/jobs/active")
    suspend fun getActiveJobs(): Response<BookingListResponse>

    @GET("api/movers/jobs/history")
    suspend fun getJobHistory(): Response<JobHistoryResponse>

    @PUT("api/movers/profile")
    suspend fun updateMoverProfile(@Body body: UpdateMoverProfileRequest): Response<MoverProfileResponse>

    @PUT("api/movers/documents")
    suspend fun updateDocuments(@Body body: UpdateDocumentsRequest): Response<MoverProfileResponse>

    // ---- Quotes: /api/quotes (customer-facing) ----
    @GET("api/quotes/booking/{bookingId}")
    suspend fun getQuotesForBooking(@Path("bookingId") bookingId: String): Response<QuoteListResponse>

    @PUT("api/quotes/{id}/accept")
    suspend fun acceptQuote(@Path("id") id: String): Response<BookingResponse>

    // ---- Payments: /api/payments ----
    @POST("api/payments/initiate")
    suspend fun initiatePayment(@Body body: InitiatePaymentRequest): Response<PaymentResponse>

    @PUT("api/payments/{id}/confirm")
    suspend fun confirmPayment(@Path("id") id: String, @Body body: ConfirmPaymentRequest): Response<PaymentResponse>

    // ---- Reviews: /api/reviews ----
    @POST("api/reviews")
    suspend fun createReview(@Body body: CreateReviewRequest): Response<ReviewResponse>

    @GET("api/reviews/mover/{moverId}")
    suspend fun getMoverReviews(@Path("moverId") moverId: String): Response<ReviewListResponse>

    // ---- Notifications: /api/notifications ----
    @GET("api/notifications")
    suspend fun getNotifications(): Response<NotificationListResponse>

    @PUT("api/notifications/{id}/read")
    suspend fun markNotificationRead(@Path("id") id: String): Response<ApiMessageResponse>

    @PUT("api/notifications/read-all")
    suspend fun markAllNotificationsRead(): Response<ApiMessageResponse>

    // ---- Upload: /api/upload (KYC docs, avatars) ----
    @Multipart
    @POST("api/upload")
    suspend fun uploadFile(@Part file: MultipartBody.Part): Response<UploadResponse>
}
