package com.packersmovers.app.ui.customer;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bJ\u0010\u0010\u0015\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u000bJ\u0006\u0010\u0019\u001a\u00020\u0013J\u0018\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u000bR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001e"}, d2 = {"Lcom/packersmovers/app/ui/customer/BookingDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/packersmovers/app/data/repository/BookingRepository;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/packersmovers/app/data/repository/BookingRepository;Landroidx/lifecycle/SavedStateHandle;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/packersmovers/app/ui/customer/BookingDetailState;", "bookingId", "", "getBookingId", "()Ljava/lang/String;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "acceptQuote", "", "quoteId", "cancelBooking", "reason", "initiatePayment", "method", "load", "submitReview", "rating", "", "comment", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class BookingDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.packersmovers.app.data.repository.BookingRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String bookingId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.packersmovers.app.ui.customer.BookingDetailState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.customer.BookingDetailState> state = null;
    
    @javax.inject.Inject()
    public BookingDetailViewModel(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.repository.BookingRepository repo, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getBookingId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.customer.BookingDetailState> getState() {
        return null;
    }
    
    public final void load() {
    }
    
    public final void acceptQuote(@org.jetbrains.annotations.NotNull()
    java.lang.String quoteId) {
    }
    
    public final void cancelBooking(@org.jetbrains.annotations.Nullable()
    java.lang.String reason) {
    }
    
    public final void initiatePayment(@org.jetbrains.annotations.NotNull()
    java.lang.String method) {
    }
    
    public final void submitReview(int rating, @org.jetbrains.annotations.Nullable()
    java.lang.String comment) {
    }
}