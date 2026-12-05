package com.sparko.matule.domain

interface ProductRepository {
    suspend fun getProducts(): List<Product>
}