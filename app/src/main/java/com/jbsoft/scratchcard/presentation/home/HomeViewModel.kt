package com.jbsoft.scratchcard.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jbsoft.scratchcard.domain.model.ScratchCard
import com.jbsoft.scratchcard.domain.usecase.GetScratchCardUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    getScratchCardUseCase: GetScratchCardUseCase
) : ViewModel() {

    val scratchCard: StateFlow<ScratchCard> = getScratchCardUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ScratchCard()
        )
}

