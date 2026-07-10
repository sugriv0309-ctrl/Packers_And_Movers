package com.packersmovers.app.ui.mover;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\fH\u00c6\u0003J[\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010!\u001a\u00020\"H\u00d6\u0001J\t\u0010#\u001a\u00020\u0005H\u00d6\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006$"}, d2 = {"Lcom/packersmovers/app/ui/mover/MoverJobsState;", "", "loading", "", "error", "", "availableJobs", "", "Lcom/packersmovers/app/data/remote/dto/Booking;", "activeJobs", "jobHistory", "earnings", "Lcom/packersmovers/app/data/remote/dto/EarningsSummary;", "(ZLjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/packersmovers/app/data/remote/dto/EarningsSummary;)V", "getActiveJobs", "()Ljava/util/List;", "getAvailableJobs", "getEarnings", "()Lcom/packersmovers/app/data/remote/dto/EarningsSummary;", "getError", "()Ljava/lang/String;", "getJobHistory", "getLoading", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class MoverJobsState {
    private final boolean loading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.packersmovers.app.data.remote.dto.Booking> availableJobs = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.packersmovers.app.data.remote.dto.Booking> activeJobs = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.packersmovers.app.data.remote.dto.Booking> jobHistory = null;
    @org.jetbrains.annotations.Nullable()
    private final com.packersmovers.app.data.remote.dto.EarningsSummary earnings = null;
    
    public MoverJobsState(boolean loading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    java.util.List<com.packersmovers.app.data.remote.dto.Booking> availableJobs, @org.jetbrains.annotations.NotNull()
    java.util.List<com.packersmovers.app.data.remote.dto.Booking> activeJobs, @org.jetbrains.annotations.NotNull()
    java.util.List<com.packersmovers.app.data.remote.dto.Booking> jobHistory, @org.jetbrains.annotations.Nullable()
    com.packersmovers.app.data.remote.dto.EarningsSummary earnings) {
        super();
    }
    
    public final boolean getLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.packersmovers.app.data.remote.dto.Booking> getAvailableJobs() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.packersmovers.app.data.remote.dto.Booking> getActiveJobs() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.packersmovers.app.data.remote.dto.Booking> getJobHistory() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.packersmovers.app.data.remote.dto.EarningsSummary getEarnings() {
        return null;
    }
    
    public MoverJobsState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.packersmovers.app.data.remote.dto.Booking> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.packersmovers.app.data.remote.dto.Booking> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.packersmovers.app.data.remote.dto.Booking> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.packersmovers.app.data.remote.dto.EarningsSummary component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.packersmovers.app.ui.mover.MoverJobsState copy(boolean loading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    java.util.List<com.packersmovers.app.data.remote.dto.Booking> availableJobs, @org.jetbrains.annotations.NotNull()
    java.util.List<com.packersmovers.app.data.remote.dto.Booking> activeJobs, @org.jetbrains.annotations.NotNull()
    java.util.List<com.packersmovers.app.data.remote.dto.Booking> jobHistory, @org.jetbrains.annotations.Nullable()
    com.packersmovers.app.data.remote.dto.EarningsSummary earnings) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}