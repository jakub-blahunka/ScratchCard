package com.jbsoft.scratchcard.presentation.scratch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jbsoft.scratchcard.domain.usecase.ScratchUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ScratchViewModel(
    private val scratchUseCase: ScratchUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ScratchUiState>(ScratchUiState.Idle)
    val uiState = _uiState.asStateFlow()

    private var scratchJob: Job? = null

    fun scratch() {
        // Cancel any previous scratching job to ensure it's "cancellable"
        scratchJob?.cancel()
        
        // Start scratching in viewModelScope, which is cancelled when the user navigates away
        scratchJob = viewModelScope.launch {
            _uiState.value = ScratchUiState.Loading
            try {
                val code = scratchUseCase()
                _uiState.value = ScratchUiState.Success(code)
            } catch (e: Exception) {
                _uiState.value = ScratchUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        scratchJob?.cancel()
    }
}

sealed class ScratchUiState {
    data object Idle : ScratchUiState()
    data object Loading : ScratchUiState()
    data class Success(val code: String) : ScratchUiState()
    data class Error(val message: String) : ScratchUiState()
}
