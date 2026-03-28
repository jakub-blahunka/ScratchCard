package com.jbsoft.scratchcard.domain.usecase

import com.jbsoft.scratchcard.domain.model.ScratchCard
import com.jbsoft.scratchcard.domain.repository.ScratchCardRepository
import kotlinx.coroutines.flow.Flow

class GetScratchCardUseCase(private val repository: ScratchCardRepository) {
    operator fun invoke(): Flow<ScratchCard> = repository.getScratchCard()
}
