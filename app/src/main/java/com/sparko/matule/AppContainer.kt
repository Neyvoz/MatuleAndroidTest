package com.sparko.matule

import com.sparko.data.FakeProductRepository
import com.sparko.matule.domain.ProductRepository

class AppContainer {
    val productRepository: ProductRepository by lazy { FakeProductRepository() }
}