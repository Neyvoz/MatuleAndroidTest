package com.sparko.network

import org.junit.Assert.assertEquals
import kotlinx.coroutines.runBlocking
import org.junit.Test


class ProductApiTest {
    @Test
    fun getProducts() = runBlocking {
        val products = ApiClient.productApi.getProducts()
        assertEquals(3, products.size)
        val first = products[0]
        assertEquals("Футболка базовая", first.title)
        assertEquals(500, first.price)
    }
}