package com.sparko.data

import com.sparko.matule.domain.Order
import com.sparko.network.OrderItemDto
import com.sparko.network.OrderRequestDto

fun Order.toDto(): OrderRequestDto = OrderRequestDto(
    total = total,
    items = items.map { OrderItemDto(id = it.productId, qty = it.quantity) },
)