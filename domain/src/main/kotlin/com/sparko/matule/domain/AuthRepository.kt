package com.sparko.matule.domain

data class Session(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long,
)

interface AuthRepository {
    suspend fun signUp(profile: UserProfile, password: String): DataResult<Unit>
    suspend fun signIn(email: String, password: String): DataResult<Session>

    suspend fun getProfile(accessToken: String): DataResult<UserProfile>
}