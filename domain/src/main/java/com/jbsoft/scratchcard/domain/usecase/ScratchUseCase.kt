package com.jbsoft.scratchcard.domain.usecase

import com.jbsoft.scratchcard.domain.model.ScratchCardState
import com.jbsoft.scratchcard.domain.repository.ScratchCardRepository
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.util.UUID

class ScratchUseCase(
    private val repository: ScratchCardRepository,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {
    suspend operator fun invoke(): String = withContext(dispatcher) {
        // 2s delay as per project brief
        delay(2000)
        val code = UUID.randomUUID().toString()
        repository.updateScratchCard(code, ScratchCardState.SCRATCHED)
        code
    }
}
