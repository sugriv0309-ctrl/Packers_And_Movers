package com.packersmovers.app.ui.customer;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006JD\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u0017J\u0006\u0010%\u001a\u00020\u0017J\u0014\u0010&\u001a\u00020\u00172\f\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00170(J\u0006\u0010)\u001a\u00020\u0017J\u0006\u0010*\u001a\u00020\u0017R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011\u00a8\u0006+"}, d2 = {"Lcom/packersmovers/app/ui/customer/CustomerViewModel;", "Landroidx/lifecycle/ViewModel;", "bookingRepo", "Lcom/packersmovers/app/data/repository/BookingRepository;", "authRepo", "Lcom/packersmovers/app/data/repository/AuthRepository;", "(Lcom/packersmovers/app/data/repository/BookingRepository;Lcom/packersmovers/app/data/repository/AuthRepository;)V", "_bookingsState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/packersmovers/app/ui/customer/CustomerBookingsState;", "_newBookingState", "Lcom/packersmovers/app/ui/customer/NewBookingState;", "_notificationsState", "Lcom/packersmovers/app/ui/customer/NotificationsState;", "bookingsState", "Lkotlinx/coroutines/flow/StateFlow;", "getBookingsState", "()Lkotlinx/coroutines/flow/StateFlow;", "newBookingState", "getNewBookingState", "notificationsState", "getNotificationsState", "createBooking", "", "pickup", "Lcom/packersmovers/app/data/remote/dto/AddressInput;", "drop", "moveDateIso", "", "homeSize", "packingType", "inventory", "", "Lcom/packersmovers/app/data/remote/dto/InventoryItemInput;", "services", "Lcom/packersmovers/app/data/remote/dto/AdditionalServicesInput;", "loadBookings", "loadNotifications", "logout", "onDone", "Lkotlin/Function0;", "markAllNotificationsRead", "resetNewBookingState", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CustomerViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.packersmovers.app.data.repository.BookingRepository bookingRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.packersmovers.app.data.repository.AuthRepository authRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.packersmovers.app.ui.customer.CustomerBookingsState> _bookingsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.customer.CustomerBookingsState> bookingsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.packersmovers.app.ui.customer.NewBookingState> _newBookingState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.customer.NewBookingState> newBookingState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.packersmovers.app.ui.customer.NotificationsState> _notificationsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.customer.NotificationsState> notificationsState = null;
    
    @javax.inject.Inject()
    public CustomerViewModel(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.repository.BookingRepository bookingRepo, @org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.repository.AuthRepository authRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.customer.CustomerBookingsState> getBookingsState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.customer.NewBookingState> getNewBookingState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.customer.NotificationsState> getNotificationsState() {
        return null;
    }
    
    public final void loadBookings() {
    }
    
    public final void createBooking(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.dto.AddressInput pickup, @org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.dto.AddressInput drop, @org.jetbrains.annotations.NotNull()
    java.lang.String moveDateIso, @org.jetbrains.annotations.NotNull()
    java.lang.String homeSize, @org.jetbrains.annotations.NotNull()
    java.lang.String packingType, @org.jetbrains.annotations.NotNull()
    java.util.List<com.packersmovers.app.data.remote.dto.InventoryItemInput> inventory, @org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.dto.AdditionalServicesInput services) {
    }
    
    public final void resetNewBookingState() {
    }
    
    public final void loadNotifications() {
    }
    
    public final void markAllNotificationsRead() {
    }
    
    public final void logout(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
}