package com.sparko.matule

import com.sparko.data.CategoryStore
import com.sparko.data.NetworkProductRepository
import com.sparko.matule.domain.ProductRepository
import com.sparko.network.ApiClient
import android.content.Context

class AppContainer(context: Context) {
    val productRepository: ProductRepository = NetworkProductRepository(ApiClient.productApi)
    val categoryStore: CategoryStore = CategoryStore(context.applicationContext)
}