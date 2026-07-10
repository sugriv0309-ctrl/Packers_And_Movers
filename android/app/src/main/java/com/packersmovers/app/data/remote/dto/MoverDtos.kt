package com.packersmovers.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class VehicleInput(
    val type: String, // mini_truck | tempo | truck_14ft | truck_17ft | truck_20ft | container
    val registrationNumber: String,
    val capacityTons: Double
)

data class ServiceAreaInput(
    val city: String,
    val state: String? = null,
    val pincode: String? = null
)

data class UpdateMoverProfileRequest(
    val companyName: String? = null,
    val gstNumber: String? = null,
    val panNumber: String? = null,
    val yearsInBusiness: Int? = null,
    val vehicles: List<VehicleInput>? = null,
    val serviceAreas: List<ServiceAreaInput>? = null,
    val isAvailable: Boolean? = null
)

data class UpdateDocumentsRequest(
    val aadharUrl: String? = null,
    val panUrl: String? = null,
    val gstCertUrl: String? = null,
    val vehicleRcUrl: String? = null
)

data class Verification(
    val status: String, // pending | under_review | verified | rejected
    val remarks: String?,
    val verifiedAt: String?
)

data class MoverProfileDto(
    @SerializedName("_id") val id: String?,
    val user: String?,
    val companyName: String?,
    val gstNumber: String?,
    val panNumber: String?,
    val yearsInBusiness: Int?,
    val vehicles: List<VehicleInput>?,
    val serviceAreas: List<ServiceAreaInput>?,
    val verification: Verification?,
    val ratingAverage: Double?,
    val ratingCount: Int?,
    val totalJobsCompleted: Int?,
    val walletBalance: Double?,
    val isAvailable: Boolean?
)

data class MoverProfileResponse(val success: Boolean, val data: MoverProfileDto?)

data class JobHistoryResponse(
    val success: Boolean,
    val count: Int,
    val data: List<Booking>,
    val earnings: EarningsSummary?
)

data class EarningsSummary(
    val walletBalance: Double,
    val totalJobsCompleted: Int
)

data class UploadResponse(val success: Boolean, val data: UploadData?)
data class UploadData(val url: String, val filename: String)
