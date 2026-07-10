package com.packersmovers.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\tH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u0006\u0010\u0011\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u001c\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\tH\u0086@\u00a2\u0006\u0002\u0010\u001cJ\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00062\u0006\u0010\f\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0006H\u0086@\u00a2\u0006\u0002\u0010!J\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0006H\u0086@\u00a2\u0006\u0002\u0010!J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00062\u0006\u0010\u0018\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\nJ$\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\'\u001a\u00020\tH\u0086@\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0006H\u0086@\u00a2\u0006\u0002\u0010!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006*"}, d2 = {"Lcom/packersmovers/app/data/repository/BookingRepository;", "", "api", "Lcom/packersmovers/app/data/remote/ApiService;", "(Lcom/packersmovers/app/data/remote/ApiService;)V", "acceptQuote", "Lcom/packersmovers/app/data/remote/ApiResult;", "Lcom/packersmovers/app/data/remote/dto/BookingResponse;", "quoteId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelBooking", "id", "reason", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmPayment", "Lcom/packersmovers/app/data/remote/dto/PaymentResponse;", "paymentId", "createBooking", "body", "Lcom/packersmovers/app/data/remote/dto/CreateBookingRequest;", "(Lcom/packersmovers/app/data/remote/dto/CreateBookingRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createReview", "Lcom/packersmovers/app/data/remote/dto/ReviewResponse;", "bookingId", "rating", "", "comment", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBookingById", "Lcom/packersmovers/app/data/remote/dto/BookingDetailResponse;", "getMyBookings", "Lcom/packersmovers/app/data/remote/dto/BookingListResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotifications", "Lcom/packersmovers/app/data/remote/dto/NotificationListResponse;", "getQuotesForBooking", "Lcom/packersmovers/app/data/remote/dto/QuoteListResponse;", "initiatePayment", "method", "markAllNotificationsRead", "Lcom/packersmovers/app/data/remote/dto/ApiMessageResponse;", "app_debug"})
public final class BookingRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.packersmovers.app.data.remote.ApiService api = null;
    
    @javax.inject.Inject()
    public BookingRepository(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createBooking(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.dto.CreateBookingRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.BookingResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMyBookings(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.BookingListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getBookingById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.BookingDetailResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object cancelBooking(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.Nullable()
    java.lang.String reason, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.BookingResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getQuotesForBooking(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.QuoteListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object acceptQuote(@org.jetbrains.annotations.NotNull()
    java.lang.String quoteId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.BookingResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object initiatePayment(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    java.lang.String method, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.PaymentResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object confirmPayment(@org.jetbrains.annotations.NotNull()
    java.lang.String paymentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.PaymentResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createReview(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, int rating, @org.jetbrains.annotations.Nullable()
    java.lang.String comment, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.ReviewResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getNotifications(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.NotificationListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markAllNotificationsRead(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.ApiMessageResponse>> $completion) {
        return null;
    }
}