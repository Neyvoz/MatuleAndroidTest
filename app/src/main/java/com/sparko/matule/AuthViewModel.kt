package com.sparko.matule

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

sealed interface LoginUiState {
    data object Idle : LoginUiState
    data object Loading : LoginUiState
    data class Success(val profile: UserProfile) : LoginUiState
    data class Error(val type: ErrorType) : LoginUiState
}

class AuthViewModel(private val repository: AuthRepository) : ViewModel() {
    private val _state = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val state: StateFlow<LoginUiState> = _state.asStateFlow()

    fun signIn(email: String, password: String) {
        if (_state.value is LoginUiState.Loading) return
        _state.value = LoginUiState.Loading
        viewModelScope.launch {
            _state.value = when (val session = repository.signIn(email, password)) {
                is DataResult.Error -> LoginUiState.Error(session.type)
                is DataResult.Success -> when (val profile =
                    repository.getProfile(session.data.accessToken)) {
                    is DataResult.Success -> LoginUiState.Success(profile.data)
                    is DataResult.Error -> {
                        android.util.Log.e("Profile", "error=${profile.type}")
                        LoginUiState.Error(profile.type)
                    }
                }
            }
        }
    }

    fun dismissError() {
        if (_state.value is LoginUiState.Error) _state.value = LoginUiState.Idle
    }
}


class AuthViewModelFactory(private val repository: AuthRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return AuthViewModel(repository) as T
    }
}