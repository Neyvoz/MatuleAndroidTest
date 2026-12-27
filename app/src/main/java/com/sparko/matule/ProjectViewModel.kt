package com.sparko.matule

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.Project
import com.sparko.matule.domain.ProjectRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ProjectUiState {
    data object Idle : ProjectUiState
    data object Loading : ProjectUiState
    data class Success(val project: Project) : ProjectUiState
    data class Error(val type: ErrorType) : ProjectUiState
}

class ProjectViewModel(private val repository: ProjectRepository) : ViewModel() {
    private val _state = MutableStateFlow<ProjectUiState>(ProjectUiState.Idle)
    val state: StateFlow<ProjectUiState> = _state.asStateFlow()

    fun create(project: Project) {
        if (_state.value is ProjectUiState.Loading) return
        _state.value = ProjectUiState.Loading
        viewModelScope.launch {
            _state.value = when (val result = repository.createProject(project)) {
                is DataResult.Success -> ProjectUiState.Success(project)
                is DataResult.Error -> ProjectUiState.Error(result.type)
            }
        }
    }

    fun dismissError() {
        if (_state.value is ProjectUiState.Error) _state.value = ProjectUiState.Idle
    }
}

class ProjectViewModelFactory(private val repository: ProjectRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        @Suppress("UNCHECKED_CAST")
        return ProjectViewModel(repository) as T
    }
}