package com.sparko.matule.domain

data class Product(
    val id: Long,
    val title: String,
    val category: String,
    val price: Int,
    val description: String,
)