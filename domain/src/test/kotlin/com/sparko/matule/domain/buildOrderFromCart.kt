package com.sparko.matule.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class buildOrderFromCart {
    @Test
    fun buildsOrderWithTotalAndQuantities() {
        val product = Product(id = 1L, title = "Футболка базовая", category = "Мужская одежда", price = 500, description = "Базовая футболка, которая должна быть в гардеробе каждого мужчины")
        val order = buildOrderFromCart(listOf(CartItem(product, quantity = 3)))
        assertEquals(1500, order.total)
        assertEquals(listOf(OrderItem(productId = 1L, quantity = 3)), order.items)
    }
}