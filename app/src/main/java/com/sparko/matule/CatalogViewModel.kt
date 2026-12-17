package com.sparko.matule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sparko.data.CategoryStore
import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ProductRepository
import com.sparko.matule.domain.filterProducts
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CatalogViewModel(
    private val repository: ProductRepository,
    private val categoryStore: CategoryStore,
) : ViewModel() {
    private val _state = MutableStateFlow<CatalogUiState>(CatalogUiState.Loading)
    private val _query = MutableStateFlow("")
    private val _category = MutableStateFlow("Все")

    val query: StateFlow<String> = _query.asStateFlow()
    val category: StateFlow<String> = _category.asStateFlow()

    val products: StateFlow<CatalogUiState> = combine(_state, _query, _category) { state, q, c ->
        when (state) {
            is CatalogUiState.Success -> CatalogUiState.Success(filterProducts(state.products, q, c))
            else -> state
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = CatalogUiState.Loading
    )

    init {
        viewModelScope.launch {
            val saved = categoryStore.category.first()
            if (saved != null) _category.value = saved
        }
        viewModelScope.launch {
            _state.value = when (val result = repository.getProducts()) {
                is DataResult.Success -> CatalogUiState.Success(result.data)
                is DataResult.Error -> CatalogUiState.Error(result.type)
            }
        }
    }

    fun onQueryChange(value: String) { _query.value = value }
    fun onCategorySelect(value: String) {
        _category.value = value
        viewModelScope.launch { categoryStore.saveCatalogCategory(value) }
    }
}

class CatalogViewModelFactory(
    private val repository: ProductRepository,
    private val categoryStore: CategoryStore,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return CatalogViewModel(repository, categoryStore) as T
    }
}