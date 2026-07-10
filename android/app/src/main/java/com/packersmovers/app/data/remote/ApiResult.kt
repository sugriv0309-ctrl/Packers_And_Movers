package com.packersmovers.app.data.remote

import com.google.gson.Gson
import retrofit2.Response

/** Uniform success/error wrapper so every ViewModel handles failures the same way. */
sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String, val code: Int? = null) : ApiResult<Nothing>()
}

private data class ErrorBody(val success: Boolean?, val message: String?)

/**
 * Wraps a Retrofit [Response], extracting the backend's `{ success, message }` error shape
 * on failure (see middleware/errorMiddleware.js) and any network/parsing exception otherwise.
 */
suspend fun <T> safeApiCall(call: suspend () -> Response<T>): ApiResult<T> {
    return try {
        val response = call()
        if (response.isSuccessful) {
            val body = response.body()
            if (body != null) ApiResult.Success(body)
            else ApiResult.Error("Empty response from server", response.code())
        } else {
            val errorMsg = try {
                val errJson = response.errorBody()?.string()
                Gson().fromJson(errJson, ErrorBody::class.java)?.message
            } catch (e: Exception) {
                null
            } ?: "Request failed (${response.code()})"
            ApiResult.Error(errorMsg, response.code())
        }
    } catch (e: java.io.IOException) {
        ApiResult.Error("Couldn't reach the server. Check your connection and try again.")
    } catch (e: Exception) {
        ApiResult.Error(e.localizedMessage ?: "Something went wrong")
    }
}
