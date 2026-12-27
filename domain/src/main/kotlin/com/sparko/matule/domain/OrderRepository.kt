package com.sparko.matule.domain

interface OrderRepository {
    suspend fun createOrder(order: Order): DataResult<Unit>
}