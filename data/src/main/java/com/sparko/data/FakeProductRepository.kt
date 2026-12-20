package com.sparko.data

import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.Product
import com.sparko.matule.domain.ProductRepository

class FakeProductRepository : ProductRepository {
    override suspend fun getProducts(): DataResult<List<Product>> = DataResult.Success(listOf(
        Product(1, "Рубашка Воскресенье для машинного вязания", "Мужская одежда", 300, "Базовая футболка, которая должна быть в гардеробе каждого мужчины"),
        Product(2, "Шорты вторник для машинного вязания", "Мужская одежда", 300, "Базовая футболка, которая должна быть в гардеробе каждого мужчины")
    )
    )
}