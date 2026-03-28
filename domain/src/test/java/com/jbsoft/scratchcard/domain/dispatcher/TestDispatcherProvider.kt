package com.jbsoft.scratchcard.domain.dispatcher

import kotlinx.coroutines.CoroutineDispatcher

class TestDispatcherProvider(
    override val io: CoroutineDispatcher,
    override val main: CoroutineDispatcher,
    override val default: CoroutineDispatcher
) : DispatcherProvider

