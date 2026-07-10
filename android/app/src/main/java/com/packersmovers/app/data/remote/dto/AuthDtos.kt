package com.packersmovers.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RegisterRequest(
    val name: String,
    val email: String,
    val phone: String,
    val password: String,
    val role: String // "customer" | "mover"
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val success: Boolean,
    val data: AuthData?
)

data class AuthData(
    @SerializedName("_id") val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val role: String,
    val token: String
)

data class MeResponse(
    val success: Boolean,
    val data: MeData?
)

data class MeData(
    val user: UserDto,
    val moverProfile: MoverProfileDto?
)

data class UserDto(
    @SerializedName("_id") val id: String,
    val name: String,
    val email: String,
    val phone: String,
    val role: String,
    val avatar: String?,
    val address: AddressDto?
)

data class AddressDto(
    val line1: String?,
    val city: String?,
    val state: String?,
    val pincode: String?
)

data class FcmTokenRequest(val fcmToken: String)

data class ApiMessageResponse(val success: Boolean, val message: String?)
