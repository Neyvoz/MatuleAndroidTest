package com.sparko.matule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sparko.matule.domain.CartItem
import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.OrderRepository
import com.sparko.matule.domain.buildOrderFromCart
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface CheckoutUiState {
    data object Idle : CheckoutUiState
    data object Loading : CheckoutUiState
    data object Success : CheckoutUiState
    data class Error(val type: ErrorType) : CheckoutUiState
}

class CheckoutViewModel(private val repository: OrderRepository) : ViewModel() {
    private val _state = MutableStateFlow<CheckoutUiState>(CheckoutUiState.Idle)
    val state: StateFlow<CheckoutUiState> = _state.asStateFlow()

    fun checkout(items: List<CartItem>) {
        if (_state.value !is CheckoutUiState.Idle || items.isEmpty()) return
        _state.value = CheckoutUiState.Loading
        viewModelScope.launch {
            _state.value = when (val result = repository.createOrder(buildOrderFromCart(items))) {
                is DataResult.Success -> CheckoutUiState.Success
                is DataResult.Error -> CheckoutUiState.Error(result.type)
            }
        }
    }

    fun dismissMessage() {
        if (_state.value is CheckoutUiState.Success || _state.value is CheckoutUiState.Error) {
            _state.value = CheckoutUiState.Idle
        }
    }
}

class CheckoutViewModelFactory(
    private val repository: OrderRepository,
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return CheckoutViewModel(repository) as T
    }
}