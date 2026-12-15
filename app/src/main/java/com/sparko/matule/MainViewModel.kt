package com.sparko.matule

import androidx.lifecycle.ViewModel
import com.sparko.matule.domain.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class MainViewModel: ViewModel() {
    private val _screen = MutableStateFlow(AppScreen.SPLASH)
    val screen: StateFlow<AppScreen> = _screen.asStateFlow()

    private val _profile = MutableStateFlow(ProfileDraft())
    val profile: StateFlow<ProfileDraft> = _profile.asStateFlow()

    private val _selectedProduct = MutableStateFlow<Product?>(null)

    val selectedProduct: StateFlow<Product?> = _selectedProduct.asStateFlow()

    private val _cart = MutableStateFlow<List<Product>>(emptyList())

    val cart: StateFlow<List<Product>> = _cart.asStateFlow()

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
        _cart.value = _cart.value + product
    }
}