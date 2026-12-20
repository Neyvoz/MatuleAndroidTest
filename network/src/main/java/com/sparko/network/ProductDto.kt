package com.sparko.network

import kotlinx.serialization.Serializable

@Serializable
data class ProductDto(
    val id: Long,
    val title: String,
    val category: String,
    val price: Int,
    val description: String = "",
)