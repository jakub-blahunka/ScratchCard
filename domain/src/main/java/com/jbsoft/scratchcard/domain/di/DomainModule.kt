package com.jbsoft.scratchcard.domain.di

import com.jbsoft.scratchcard.domain.usecase.ActivateUseCase
import com.jbsoft.scratchcard.domain.usecase.GetScratchCardUseCase
import com.jbsoft.scratchcard.domain.usecase.ScratchUseCase
import kotlinx.coroutines.Dispatchers
import org.koin.core.qualifier.named
import org.koin.dsl.module

val domainModule = module {
    single(named("IO")) { Dispatchers.IO }
    single(named("Main")) { Dispatchers.Main }
    single(named("Default")) { Dispatchers.Default }

    factory { GetScratchCardUseCase(get()) }
    factory { ScratchUseCase(get(), get(named("IO"))) }
    factory { ActivateUseCase(get(), get(named("IO"))) }
}
