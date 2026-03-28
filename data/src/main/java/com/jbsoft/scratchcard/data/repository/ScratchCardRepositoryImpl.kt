package com.jbsoft.scratchcard.data.repository

import android.util.Log
import com.jbsoft.scratchcard.data.remote.O2ApiService
import com.jbsoft.scratchcard.domain.model.ScratchCard
import com.jbsoft.scratchcard.domain.model.ScratchCardState
import com.jbsoft.scratchcard.domain.repository.ScratchCardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.math.log

class ScratchCardRepositoryImpl(
    private val apiService: O2ApiService
) : ScratchCardRepository {

    private val _scratchCard = MutableStateFlow(ScratchCard())
    
    override fun getScratchCard(): Flow<ScratchCard> = _scratchCard.asStateFlow()

    override suspend fun updateScratchCard(code: String, state: ScratchCardState) {
        _scratchCard.value = ScratchCard(code = code, state = state)
    }

    override suspend fun fetchVersion(code: String): Int {
        val response = apiService.getVersion(code)
        return response.android ?: 0
    }
}
