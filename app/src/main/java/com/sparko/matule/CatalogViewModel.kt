package com.sparko.matule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sparko.matule.domain.Product
import com.sparko.matule.domain.ProductRepository
import com.sparko.matule.domain.filterProducts
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CatalogViewModel(
    private val repository: ProductRepository
): ViewModel() {
    private val _products = MutableStateFlow<List< Product>>(emptyList())
    private val _query = MutableStateFlow("")
    private val _category = MutableStateFlow("Все")

    val query: StateFlow<String> = _query.asStateFlow()
    val category: StateFlow<String> = _category.asStateFlow()
    val products: StateFlow<List<Product>> = combine(_products, _query, _category) {all, q, c ->
        filterProducts(all, q, c)
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    init {
        viewModelScope.launch {
            _products.value = repository.getProducts()
        }
    }
    fun onQueryChange(value: String) { _query.value = value }
    fun onCategorySelect(value: String) { _category.value = value }
}

class CatalogViewModelFactory(
    private val repository: ProductRepository
): ViewModelProvider.Factory {
    override fun <T: ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return CatalogViewModel(repository) as T
    }
}