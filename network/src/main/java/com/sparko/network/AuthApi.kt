package com.sparko.network

import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.http.Query

interface AuthApi {
    @POST("signup")
    suspend fun signUp(@Body credentialsDto: CredentialsDto)

    @POST("token")
    suspend fun signIn(
        @Query("grand_type") grandType: String,
        @Body credentialsDto: CredentialsDto,
    ): SessionDto
}