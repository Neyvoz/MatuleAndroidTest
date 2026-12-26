package com.sparko.network

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface AuthApi {
    @POST("token")
    suspend fun signIn(
        @Query("grant_type") grantType: String,
        @Body credentialsDto: CredentialsDto,
    ): SessionDto

    @POST("signup")
    suspend fun signUp(@Body request: SignUpRequestDto)

    @GET("user")
    suspend fun getUser(@Header("Authorization") bearer: String): UserDto
}