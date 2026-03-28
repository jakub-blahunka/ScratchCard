package com.jbsoft.scratchcard.presentation.activation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.jbsoft.scratchcard.worker.ActivateWorker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import kotlinx.coroutines.flow.collectLatest

class ActivationViewModel(
    private val workManager: WorkManager
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<ActivationUiState>(ActivationUiState.Idle)
    val uiState = _uiState.asStateFlow()

    fun activate(code: String) {
        _uiState.value = ActivationUiState.Loading
        val request = ActivateWorker.create(code)
        workManager.enqueue(request)
        observeWork(request.id)
    }

    private fun observeWork(workId: UUID) {
        viewModelScope.launch {
            workManager.getWorkInfoByIdFlow(workId).collectLatest { info ->
                if (info != null) {
                    when (info.state) {
                        WorkInfo.State.SUCCEEDED -> {
                            val version = info.outputData.getInt(ActivateWorker.KEY_VERSION, -1)
                            _uiState.update { ActivationUiState.Success(version) }
                        }
                        WorkInfo.State.FAILED -> {
                            val error = info.outputData.getString(ActivateWorker.KEY_ERROR) ?: "Activation failed"
                            _uiState.update { ActivationUiState.Error(error) }
                        }
                        WorkInfo.State.RUNNING -> {
                            _uiState.update { ActivationUiState.Loading }
                        }
                        else -> {}
                    }
                }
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
