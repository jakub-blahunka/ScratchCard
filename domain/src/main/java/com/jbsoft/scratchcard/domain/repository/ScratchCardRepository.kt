package com.jbsoft.scratchcard.domain.repository

import com.jbsoft.scratchcard.domain.model.ScratchCard
import com.jbsoft.scratchcard.domain.model.ScratchCardState
import kotlinx.coroutines.flow.Flow

interface ScratchCardRepository {
    fun getScratchCard(): Flow<ScratchCard>
    suspend fun updateScratchCard(code: String, state: ScratchCardState)
    suspend fun fetchVersion(code: String): Int
}
