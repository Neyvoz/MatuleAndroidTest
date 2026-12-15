package com.sparko.matule.domain

interface ProductRepository {
    suspend fun getProducts(): DataResult<List<Product>>
}