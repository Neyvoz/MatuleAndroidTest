package com.sparko.matule.domain

data class OrderItem(
    val productId: Long,
    val quantity: Int,
)

data class Order(
    val total: Int,
    val items: List<OrderItem>,
)

fun buildOrderFromCart(item: List<CartItem>): Order {
    return Order(
        total = item.totalPrice(),
        items = item.map { OrderItem(productId = it.product.id, quantity = it.quantity) },
    )
}