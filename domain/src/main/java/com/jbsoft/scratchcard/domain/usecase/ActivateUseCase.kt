package com.jbsoft.scratchcard.domain.usecase

import com.jbsoft.scratchcard.domain.model.ScratchCardState
import com.jbsoft.scratchcard.domain.repository.ScratchCardRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ActivateUseCase(
    private val repository: ScratchCardRepository,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend operator fun invoke(code: String): Result<Int> = withContext(dispatcher) {
        try {
            val version = repository.fetchVersion(code)
            if (version > 277028) {
                repository.updateScratchCard(code, ScratchCardState.ACTIVATED)
                Result.success(version)
            } else {
                Result.failure(Exception("Activation failed: Version $version is below threshold"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
