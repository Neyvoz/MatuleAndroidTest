package com.sparko.network

import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface OrderApi {
    @POST("orders")
    suspend fun createOrder(
        @Body order: OrderRequestDto,
        @Header("Prefer") prefer: String,
    )
}