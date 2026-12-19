package com.sparko.matule.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class FilterProductsTest {
    @Test
    fun emptyQueryReturnsAllProducts() {
        val product = listOf(
            Product(id = 1L, title = "Футболка базовая", category = "Мужская одежда", price = 500),
            Product(id = 2L, title = "Платье летнее", category = "Женская одежда", price = 1200),
        )
        val result = filterProducts(product, "", "Все")
        assertEquals(2, result.size)
    }

    @Test
    fun categoryFilterKeepsOnlyMatching() {
        val product = listOf(
            Product(id = 1L, title = "Футболка базовая", category = "Мужская одежда", price = 500),
            Product(id = 2L, title = "Платье летнее", category = "Женская одежда", price = 1200),
        )
        val result = filterProducts(product, "", "Мужчинам")
        assertEquals(1, result.size)
        assertEquals("Мужская одежда", result[0].category)
    }
}