package com.sparko.matule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sparko.data.CartStore
import com.sparko.data.SessionStore
import com.sparko.data.toDomain
import com.sparko.data.toStored
import com.sparko.matule.domain.AuthRepository
import com.sparko.matule.domain.CartItem
import com.sparko.matule.domain.Product
import com.sparko.matule.domain.Project
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNot
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(private val cartStore: CartStore): ViewModel() {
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
        persistCard()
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
        persistCard()
    }

    fun removeFromCart(productId: Long) {
        _cart.update { items ->
            items.filterNot { it.product.id == productId}
        }
        persistCard()
    }

    fun addProject(project: Project) {
        _project.value = _project.value + project
    }

    fun clearCart() {
        _cart.value = emptyList()
    }

    init {
        viewModelScope.launch {
            val stored = cartStore.items.first()
            _cart.value = stored.map { it.toDomain() }
        }
    }

    private fun persistCard() {
        viewModelScope.launch {
            cartStore.save(_cart.value.map { it.toStored() })
        }
    }
}

class MainViewModelFactory(private val cartStore: CartStore) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return MainViewModel(cartStore) as T
    }
}