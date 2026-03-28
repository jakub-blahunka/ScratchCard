package com.jbsoft.scratchcard.presentation.activation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jbsoft.scratchcard.domain.usecase.ActivateUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ActivationViewModel(
    private val activateUseCase: ActivateUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ActivationUiState>(ActivationUiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun activate(code: String) {
        viewModelScope.launch {
            _uiState.value = ActivationUiState.Loading
            val result = activateUseCase(code)
            if (result.isSuccess) {
                _uiState.value = ActivationUiState.Success(result.getOrThrow())
            } else {
                _uiState.value = ActivationUiState.Error(result.exceptionOrNull()?.message ?: "Activation failed")
            }
        }
    }

    fun resetState() {
        _uiState.value = ActivationUiState.Idle
    }
}

sealed class ActivationUiState {
    data object Idle : ActivationUiState()
    data object Loading : ActivationUiState()
    data class Success(val version: Int) : ActivationUiState()
    data class Error(val message: String) : ActivationUiState()
}
