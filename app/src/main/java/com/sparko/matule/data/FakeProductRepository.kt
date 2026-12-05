package com.sparko.matule.data

import com.sparko.matule.domain.Product
import com.sparko.matule.domain.ProductRepository

class FakeProductRepository : ProductRepository {
    override suspend fun getProducts(): List<Product> = listOf(
        Product(1, "Рубашка Воскресенье для машинного вязания", "Мужская одежда", 300),
        Product(2, "Шорты вторник для машинного вязания", "Мужская одежда", 300)
    )
}