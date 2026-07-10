package com.packersmovers.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086@\u00a2\u0006\u0002\u0010\bJ@\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0015J.\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0086@\u00a2\u0006\u0002\u0010\u001aJ\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00062\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010\u001fJ\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u00062\u0006\u0010\u001d\u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010\"J,\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\'J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00062\u0006\u0010*\u001a\u00020+H\u0086@\u00a2\u0006\u0002\u0010,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2 = {"Lcom/packersmovers/app/data/repository/MoverRepository;", "", "api", "Lcom/packersmovers/app/data/remote/ApiService;", "(Lcom/packersmovers/app/data/remote/ApiService;)V", "getActiveJobs", "Lcom/packersmovers/app/data/remote/ApiResult;", "Lcom/packersmovers/app/data/remote/dto/BookingListResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAvailableJobs", "getJobHistory", "Lcom/packersmovers/app/data/remote/dto/JobHistoryResponse;", "submitQuote", "Lcom/packersmovers/app/data/remote/dto/QuoteResponse;", "bookingId", "", "price", "", "vehicleType", "hours", "notes", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBookingStatus", "Lcom/packersmovers/app/data/remote/dto/BookingResponse;", "status", "note", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDocuments", "Lcom/packersmovers/app/data/remote/dto/MoverProfileResponse;", "body", "Lcom/packersmovers/app/data/remote/dto/UpdateDocumentsRequest;", "(Lcom/packersmovers/app/data/remote/dto/UpdateDocumentsRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfile", "Lcom/packersmovers/app/data/remote/dto/UpdateMoverProfileRequest;", "(Lcom/packersmovers/app/data/remote/dto/UpdateMoverProfileRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTracking", "Lcom/packersmovers/app/data/remote/dto/ApiMessageResponse;", "lat", "lng", "(Ljava/lang/String;DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadFile", "Lcom/packersmovers/app/data/remote/dto/UploadResponse;", "file", "Ljava/io/File;", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class MoverRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.packersmovers.app.data.remote.ApiService api = null;
    
    @javax.inject.Inject()
    public MoverRepository(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.ApiService api) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getAvailableJobs(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.BookingListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object submitQuote(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, double price, @org.jetbrains.annotations.NotNull()
    java.lang.String vehicleType, @org.jetbrains.annotations.Nullable()
    java.lang.Double hours, @org.jetbrains.annotations.Nullable()
    java.lang.String notes, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.QuoteResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getActiveJobs(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.BookingListResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getJobHistory(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.JobHistoryResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateTracking(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, double lat, double lng, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.ApiMessageResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateBookingStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.Nullable()
    java.lang.String note, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.BookingResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateProfile(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.dto.UpdateMoverProfileRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.MoverProfileResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateDocuments(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.dto.UpdateDocumentsRequest body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.MoverProfileResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object uploadFile(@org.jetbrains.annotations.NotNull()
    java.io.File file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.packersmovers.app.data.remote.ApiResult<com.packersmovers.app.data.remote.dto.UploadResponse>> $completion) {
        return null;
    }
}