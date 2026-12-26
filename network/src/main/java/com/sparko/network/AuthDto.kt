package com.sparko.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class CredentialsDto(
    val email: String,
    val password: String,
)

@Serializable
data class SessionDto(
    @SerialName("access_token") val accessToken: String,
    @SerialName("refresh_token") val refreshToken: String,
    @SerialName("expires_in") val expiresIn: Long,
)

@Serializable
data class SignUpRequestDto(
    val email: String,
    val password: String,
    val data: Map<String, String>,
)

@Serializable
data class UserDto(
    val id: String,
    val email: String? = null,
    @SerialName("user_metadata") val userMetadata: Map<String, JsonElement>? = null,
)