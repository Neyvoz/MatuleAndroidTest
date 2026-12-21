package com.sparko.matule

import com.sparko.data.CategoryStore
import com.sparko.data.NetworkProductRepository
import com.sparko.matule.domain.ProductRepository
import com.sparko.network.ApiClient
import android.content.Context
import com.sparko.data.NetworkOrderRepository
import com.sparko.matule.domain.OrderRepository

class AppContainer(context: Context) {
    val productRepository: ProductRepository = NetworkProductRepository(ApiClient.productApi)
    val categoryStore: CategoryStore = CategoryStore(context.applicationContext)

    val orderRepository: OrderRepository = NetworkOrderRepository(ApiClient.orderApi)
}