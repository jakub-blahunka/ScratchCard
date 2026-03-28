package com.jbsoft.scratchcard.domain.model

data class ScratchCard(
    val code: String? = null,
    val state: ScratchCardState = ScratchCardState.UNSCRATCHED
)
