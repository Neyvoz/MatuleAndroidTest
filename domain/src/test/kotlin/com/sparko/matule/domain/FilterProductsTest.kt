package com.sparko.matule.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class FilterProductsTest {
    @Test
    fun emptyQueryReturnsAllProducts() {
        val product = listOf(
            Product(id = 1L, title = "Футболка базовая", category = "Мужская одежда", price = 500, description = "Базовая футболка, которая должна быть в гардеробе каждого мужчины"),
            Product(id = 2L, title = "Платье летнее", category = "Женская одежда", price = 1200, description = "Лучший вариант для летнего сезона, только для дам ценителей"),
        )
        val result = filterProducts(product, "", "Все")
        assertEquals(2, result.size)
    }

    @Test
    fun categoryFilterKeepsOnlyMatching() {
        val product = listOf(
            Product(id = 1L, title = "Футболка базовая", category = "Мужская одежда", price = 500, description = "Базовая футболка, которая должна быть в гардеробе каждого мужчины"),
            Product(id = 2L, title = "Платье летнее", category = "Женская одежда", price = 1200, description = "Лучший вариант для летнего сезона, только для дам ценителей"),
        )
        val result = filterProducts(product, "", "Мужчинам")
        assertEquals(1, result.size)
        assertEquals("Мужская одежда", result[0].category)
    }

    @Test
    fun queryMatchesDescription() {
        val product = listOf(
            Product(id = 1L, title = "Футболка базовая", category = "Мужская одежда", price = 500, description = "Базовая футболка, которая должна быть в гардеробе каждого мужчины"),
            Product(id = 2L, title = "Платье летнее", category = "Женская одежда", price = 1200, description = "Лучший вариант для летнего сезона, только для дам ценителей"),
        )
        val result = filterProducts(product, "гардеробе", "Все")
        assertEquals(1, result.size)
        assertEquals(1L, result[0].id)
    }

    @Test
    fun totalPriceCountsQuantity() {
        val product = Product(id = 1L, title = "Футболка базовая", category = "Мужская одежда", price = 500, description = "Базовая футболка, которая должна быть в гардеробе каждого мужчины")
        val cart = listOf(CartItem(product = product, quantity = 3))
        assertEquals(1500, cart.totalPrice())
    }
}