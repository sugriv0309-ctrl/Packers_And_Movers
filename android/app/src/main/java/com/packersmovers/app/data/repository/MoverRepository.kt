package com.packersmovers.app.data.repository

import com.packersmovers.app.data.remote.ApiService
import com.packersmovers.app.data.remote.dto.*
import com.packersmovers.app.data.remote.safeApiCall
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MoverRepository @Inject constructor(private val api: ApiService) {

    suspend fun getAvailableJobs() = safeApiCall { api.getAvailableJobs() }

    suspend fun submitQuote(bookingId: String, price: Double, vehicleType: String, hours: Double?, notes: String?) =
        safeApiCall { api.submitQuote(bookingId, SubmitQuoteRequest(price, vehicleType, hours, notes)) }

    suspend fun getActiveJobs() = safeApiCall { api.getActiveJobs() }

    suspend fun getJobHistory() = safeApiCall { api.getJobHistory() }

    suspend fun updateTracking(bookingId: String, lat: Double, lng: Double) =
        safeApiCall { api.updateTracking(bookingId, TrackingUpdateRequest(lat, lng)) }

    suspend fun updateBookingStatus(bookingId: String, status: String, note: String?) =
        safeApiCall { api.updateBookingStatus(bookingId, StatusUpdateRequest(status, note)) }

    suspend fun updateProfile(body: UpdateMoverProfileRequest) = safeApiCall { api.updateMoverProfile(body) }

    suspend fun updateDocuments(body: UpdateDocumentsRequest) = safeApiCall { api.updateDocuments(body) }

    suspend fun uploadFile(file: File): com.packersmovers.app.data.remote.ApiResult<UploadResponse> {
        val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
        val part = MultipartBody.Part.createFormData("file", file.name, requestFile)
        return safeApiCall { api.uploadFile(part) }
    }
}
