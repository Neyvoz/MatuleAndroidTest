package com.sparko.data

import kotlinx.serialization.Serializable

@Serializable
data class CartItemStored(
    val productId: Long,
    val title: String,
    val category: String,
    val price: Int,
    val description: String,
    val quantity: Int,
)