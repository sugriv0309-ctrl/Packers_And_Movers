package com.packersmovers.app.data.remote.dto;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\u0002\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001aJ\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00c6\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tH\u00c6\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013Jn\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00c6\u0001\u00a2\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\'\u001a\u00020\u0007H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\r\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006)"}, d2 = {"Lcom/packersmovers/app/data/remote/dto/UpdateMoverProfileRequest;", "", "companyName", "", "gstNumber", "panNumber", "yearsInBusiness", "", "vehicles", "", "Lcom/packersmovers/app/data/remote/dto/VehicleInput;", "serviceAreas", "Lcom/packersmovers/app/data/remote/dto/ServiceAreaInput;", "isAvailable", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V", "getCompanyName", "()Ljava/lang/String;", "getGstNumber", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPanNumber", "getServiceAreas", "()Ljava/util/List;", "getVehicles", "getYearsInBusiness", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/packersmovers/app/data/remote/dto/UpdateMoverProfileRequest;", "equals", "other", "hashCode", "toString", "app_debug"})
public final class UpdateMoverProfileRequest {
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String companyName = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String gstNumber = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String panNumber = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer yearsInBusiness = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.packersmovers.app.data.remote.dto.VehicleInput> vehicles = null;
    @org.jetbrains.annotations.Nullable()
    private final java.util.List<com.packersmovers.app.data.remote.dto.ServiceAreaInput> serviceAreas = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Boolean isAvailable = null;
    
    public UpdateMoverProfileRequest(@org.jetbrains.annotations.Nullable()
    java.lang.String companyName, @org.jetbrains.annotations.Nullable()
    java.lang.String gstNumber, @org.jetbrains.annotations.Nullable()
    java.lang.String panNumber, @org.jetbrains.annotations.Nullable()
    java.lang.Integer yearsInBusiness, @org.jetbrains.annotations.Nullable()
    java.util.List<com.packersmovers.app.data.remote.dto.VehicleInput> vehicles, @org.jetbrains.annotations.Nullable()
    java.util.List<com.packersmovers.app.data.remote.dto.ServiceAreaInput> serviceAreas, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean isAvailable) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCompanyName() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getGstNumber() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPanNumber() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getYearsInBusiness() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.packersmovers.app.data.remote.dto.VehicleInput> getVehicles() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.packersmovers.app.data.remote.dto.ServiceAreaInput> getServiceAreas() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Boolean isAvailable() {
        return null;
    }
    
    public UpdateMoverProfileRequest() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.packersmovers.app.data.remote.dto.VehicleInput> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.util.List<com.packersmovers.app.data.remote.dto.ServiceAreaInput> component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Boolean component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.packersmovers.app.data.remote.dto.UpdateMoverProfileRequest copy(@org.jetbrains.annotations.Nullable()
    java.lang.String companyName, @org.jetbrains.annotations.Nullable()
    java.lang.String gstNumber, @org.jetbrains.annotations.Nullable()
    java.lang.String panNumber, @org.jetbrains.annotations.Nullable()
    java.lang.Integer yearsInBusiness, @org.jetbrains.annotations.Nullable()
    java.util.List<com.packersmovers.app.data.remote.dto.VehicleInput> vehicles, @org.jetbrains.annotations.Nullable()
    java.util.List<com.packersmovers.app.data.remote.dto.ServiceAreaInput> serviceAreas, @org.jetbrains.annotations.Nullable()
    java.lang.Boolean isAvailable) {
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