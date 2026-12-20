package com.sparko.data

import com.sparko.network.ProductDto
import org.junit.Assert.assertEquals
import org.junit.Test

class ProductMapperTest {
    @Test
    fun domainProductDTOMapper() {
        val productDTO = ProductDto(id = 1L, title = "Футболка базовая", category = "Мужская одежда", price = 500, "Базовая футболка, которая должна быть в гардеробе каждого мужчины")
        val domainProduct = productDTO.toDomain()
        assertEquals(1, domainProduct.id)
        assertEquals("Футболка базовая", domainProduct.title)
        assertEquals("Мужская одежда", domainProduct.category)
        assertEquals(500, domainProduct.price)
    }
}