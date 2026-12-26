package com.sparko.matule

import com.sparko.data.CategoryStore
import com.sparko.data.NetworkProductRepository
import com.sparko.matule.domain.ProductRepository
import com.sparko.network.ApiClient
import android.content.Context
import com.sparko.data.CartStore
import com.sparko.data.NetworkAuthRepository
import com.sparko.data.NetworkOrderRepository
import com.sparko.data.NetworkProjectRepository
import com.sparko.data.SessionStore
import com.sparko.matule.domain.AuthRepository
import com.sparko.matule.domain.OrderRepository
import com.sparko.matule.domain.ProjectRepository

class AppContainer(context: Context) {
    val productRepository: ProductRepository = NetworkProductRepository(ApiClient.productApi)
    val categoryStore: CategoryStore = CategoryStore(context.applicationContext)
    val orderRepository: OrderRepository = NetworkOrderRepository(ApiClient.orderApi)

    val authRepository: AuthRepository = NetworkAuthRepository(ApiClient.authApi)
    val sessionStore: SessionStore = SessionStore(context.applicationContext)

    val cartStore: CartStore = CartStore(context.applicationContext)

    val projectRepository: ProjectRepository = NetworkProjectRepository(ApiClient.projectApi)
}