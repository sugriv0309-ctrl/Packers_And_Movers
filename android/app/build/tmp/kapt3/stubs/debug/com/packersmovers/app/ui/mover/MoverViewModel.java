package com.packersmovers.app.ui.mover;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u0017J\u0014\u0010\u001b\u001a\u00020\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00170\u001dJ\u0006\u0010\u001e\u001a\u00020\u0017J\u000e\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!J7\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020$2\b\u0010(\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010$\u00a2\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-J\"\u0010.\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$2\u0006\u0010/\u001a\u00020$2\n\b\u0002\u00100\u001a\u0004\u0018\u00010$J\u001e\u00101\u001a\u00020\u00172\u0006\u0010#\u001a\u00020$2\u0006\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020&R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00064"}, d2 = {"Lcom/packersmovers/app/ui/mover/MoverViewModel;", "Landroidx/lifecycle/ViewModel;", "repo", "Lcom/packersmovers/app/data/repository/MoverRepository;", "authRepo", "Lcom/packersmovers/app/data/repository/AuthRepository;", "(Lcom/packersmovers/app/data/repository/MoverRepository;Lcom/packersmovers/app/data/repository/AuthRepository;)V", "_jobsState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/packersmovers/app/ui/mover/MoverJobsState;", "_profileState", "Lcom/packersmovers/app/ui/mover/MoverProfileState;", "_quoteState", "Lcom/packersmovers/app/ui/mover/QuoteSubmitState;", "jobsState", "Lkotlinx/coroutines/flow/StateFlow;", "getJobsState", "()Lkotlinx/coroutines/flow/StateFlow;", "profileState", "getProfileState", "quoteState", "getQuoteState", "loadActiveJobs", "", "loadAvailableJobs", "loadJobHistory", "loadProfile", "logout", "onDone", "Lkotlin/Function0;", "resetQuoteState", "saveProfile", "body", "Lcom/packersmovers/app/data/remote/dto/UpdateMoverProfileRequest;", "submitQuote", "bookingId", "", "price", "", "vehicleType", "hours", "notes", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/Double;Ljava/lang/String;)V", "toggleAvailability", "isAvailable", "", "updateJobStatus", "status", "note", "updateLocation", "lat", "lng", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class MoverViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.packersmovers.app.data.repository.MoverRepository repo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.packersmovers.app.data.repository.AuthRepository authRepo = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.packersmovers.app.ui.mover.MoverJobsState> _jobsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.mover.MoverJobsState> jobsState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.packersmovers.app.ui.mover.MoverProfileState> _profileState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.mover.MoverProfileState> profileState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.packersmovers.app.ui.mover.QuoteSubmitState> _quoteState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.mover.QuoteSubmitState> quoteState = null;
    
    @javax.inject.Inject()
    public MoverViewModel(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.repository.MoverRepository repo, @org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.repository.AuthRepository authRepo) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.mover.MoverJobsState> getJobsState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.mover.MoverProfileState> getProfileState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.packersmovers.app.ui.mover.QuoteSubmitState> getQuoteState() {
        return null;
    }
    
    public final void loadAvailableJobs() {
    }
    
    public final void loadActiveJobs() {
    }
    
    public final void loadJobHistory() {
    }
    
    public final void submitQuote(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, double price, @org.jetbrains.annotations.NotNull()
    java.lang.String vehicleType, @org.jetbrains.annotations.Nullable()
    java.lang.Double hours, @org.jetbrains.annotations.Nullable()
    java.lang.String notes) {
    }
    
    public final void resetQuoteState() {
    }
    
    public final void updateJobStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.Nullable()
    java.lang.String note) {
    }
    
    public final void updateLocation(@org.jetbrains.annotations.NotNull()
    java.lang.String bookingId, double lat, double lng) {
    }
    
    public final void loadProfile() {
    }
    
    public final void saveProfile(@org.jetbrains.annotations.NotNull()
    com.packersmovers.app.data.remote.dto.UpdateMoverProfileRequest body) {
    }
    
    public final void toggleAvailability(boolean isAvailable) {
    }
    
    public final void logout(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDone) {
    }
}