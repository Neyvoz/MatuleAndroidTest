package com.sparko.matule

import com.sparko.data.NetworkProductRepository
import com.sparko.matule.domain.ProductRepository
import com.sparko.network.ApiClient

class AppContainer {
    val productRepository: ProductRepository = NetworkProductRepository(ApiClient.productApi)
}