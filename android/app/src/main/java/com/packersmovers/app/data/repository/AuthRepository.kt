package com.packersmovers.app.data.repository

import com.packersmovers.app.data.local.SessionManager
import com.packersmovers.app.data.remote.ApiResult
import com.packersmovers.app.data.remote.ApiService
import com.packersmovers.app.data.remote.dto.*
import com.packersmovers.app.data.remote.safeApiCall
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val api: ApiService,
    private val session: SessionManager
) {
    suspend fun register(name: String, email: String, phone: String, password: String, role: String): ApiResult<AuthData> {
        val result = safeApiCall { api.register(RegisterRequest(name, email, phone, password, role)) }
        return persistIfSuccess(result)
    }

    suspend fun login(email: String, password: String): ApiResult<AuthData> {
        val result = safeApiCall { api.login(LoginRequest(email, password)) }
        return persistIfSuccess(result)
    }

    private suspend fun persistIfSuccess(result: ApiResult<AuthResponse>): ApiResult<AuthData> {
        return when (result) {
            is ApiResult.Success -> {
                val data = result.data.data
                if (data != null) {
                    session.saveSession(data.token, data.role, data.id, data.name, data.email)
                    ApiResult.Success(data)
                } else {
                    ApiResult.Error("Unexpected empty response from server")
                }
            }
            is ApiResult.Error -> ApiResult.Error(result.message, result.code)
        }
    }

    suspend fun getMe(): ApiResult<MeData> {
        val result = safeApiCall { api.getMe() }
        return when (result) {
            is ApiResult.Success -> result.data.data?.let { ApiResult.Success(it) }
                ?: ApiResult.Error("Unexpected empty response from server")
            is ApiResult.Error -> ApiResult.Error(result.message, result.code)
        }
    }

    suspend fun updateFcmToken(token: String) = safeApiCall { api.updateFcmToken(FcmTokenRequest(token)) }

    suspend fun logout() = session.clear()

    suspend fun isLoggedIn(): Boolean = session.isLoggedIn()
    suspend fun getRole(): String? = session.getRole()
}
