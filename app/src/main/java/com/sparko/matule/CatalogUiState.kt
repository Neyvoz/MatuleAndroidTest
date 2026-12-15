package com.sparko.matule

import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.Product

sealed interface CatalogUiState {
    data object Loading: CatalogUiState
    data class Success(val products: List<Product>): CatalogUiState
    data class Error(val type: ErrorType): CatalogUiState
}