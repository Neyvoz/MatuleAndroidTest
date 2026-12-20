package com.sparko.matule.domain

data class CartItem(
    val product: Product,
    val quantity: Int,
)

fun List<CartItem>.totalPrice(): Int = sumOf { it.product.price * it.quantity }