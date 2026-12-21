package com.sparko.matule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sparko.matule.domain.CartItem
import com.sparko.matule.domain.Product
import com.sparko.matule.domain.Project
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class MainViewModel: ViewModel() {
    private val _screen = MutableStateFlow(AppScreen.SPLASH)
    val screen: StateFlow<AppScreen> = _screen.asStateFlow()

    private val _profile = MutableStateFlow(ProfileDraft())
    val profile: StateFlow<ProfileDraft> = _profile.asStateFlow()

    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct.asStateFlow()

    private val _cart = MutableStateFlow<List<CartItem>>(emptyList())
    val cart: StateFlow<List<CartItem>> = _cart.asStateFlow()

    private val _project = MutableStateFlow<List<Project>>(emptyList())
    val project: StateFlow<List<Project>> = _project.asStateFlow()


    fun navigate(to: AppScreen) {
        _screen.value = to
    }

    fun saveProfile(first: String, last: String, email: String) {
        _profile.value = ProfileDraft(first, last, email)
    }

    fun selectProduct(product: Product) {
        _selectedProduct.value = product
    }

    fun addToCart(product: Product) {
        _cart.update { items ->
            if (items.any { it.product.id == product.id}) {
                items.map {
                    if (it.product.id == product.id) it.copy(quantity = it.quantity + 1) else it
                }
            } else {
                items + CartItem(product = product, quantity = 1)
            }
        }
    }

    fun changeQuantity(productId: Long, delta: Int) {
        _cart.update { items ->
            items.mapNotNull { item ->
                if (item.product.id != productId) {
                    item
                } else {
                    val newQuantity = item.quantity + delta
                    if (newQuantity <= 0) null else item.copy(quantity = newQuantity)
                }
            }
        }
    }

    fun removeFromCart(productId: Long) {
        _cart.update { items ->
            items.filterNot { it.product.id == productId}
        }
    }

    fun addProject(project: Project) {
        _project.value = _project.value + project
    }

    fun clearCart() {
        _cart.value = emptyList()
    }
}