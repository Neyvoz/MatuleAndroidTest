package com.sparko.network

import kotlinx.serialization.Serializable

@Serializable
data class OrderRequestDto(
    val total: Int,
    val items: List<OrderItemDto>,
)

@Serializable
data class OrderItemDto(
    val id: Long,
    val qty: Int,
)