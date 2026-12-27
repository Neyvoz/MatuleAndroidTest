package com.sparko.matule

import android.provider.ContactsContract
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sparko.matule.domain.AuthRepository
import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.UserProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface RegisterUiState {
    data object Idle : RegisterUiState
    data object Loading : RegisterUiState
    data object Success : RegisterUiState
    data class Error(val type: ErrorType) : RegisterUiState
}

class RegisterViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _state = MutableStateFlow<RegisterUiState>(RegisterUiState.Idle)
    val state: StateFlow<RegisterUiState> = _state.asStateFlow()

    fun signUp(profile: UserProfile, password: String) {
        if (_state.value is RegisterUiState.Loading) return
        _state.value = RegisterUiState.Loading
        viewModelScope.launch {
            _state.value = when (val result = repository.signUp(profile, password)) {
                is DataResult.Success -> RegisterUiState.Success
                is DataResult.Error -> RegisterUiState.Error(result.type)
            }
        }
    }

    fun dismissError() {
        if (_state.value is RegisterUiState.Error) _state.value = RegisterUiState.Idle
    }
}

class RegisterViewModelFactory(private val repository: AuthRepository) :
    ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return RegisterViewModel(repository) as T
    }
}

internal fun registerErrorMessage(type: ErrorType): String = when (type) {
    ErrorType.EMAIL_ALREADY_EXISTS -> "Такая почта уже зарегистрирована"
    ErrorType.NETWORK -> "Нет соединения с интернетом"
    else -> "Не удалось создать аккаунт, попробуйте позже"
}