package com.jbsoft.scratchcard.domain.di

import com.jbsoft.scratchcard.domain.dispatcher.DefaultDispatcherProvider
import com.jbsoft.scratchcard.domain.dispatcher.DispatcherProvider
import com.jbsoft.scratchcard.domain.usecase.ActivateUseCase
import com.jbsoft.scratchcard.domain.usecase.GetScratchCardUseCase
import com.jbsoft.scratchcard.domain.usecase.ScratchUseCase
import org.koin.dsl.module

val domainModule = module {
    factory<DispatcherProvider> { DefaultDispatcherProvider() }

    factory { GetScratchCardUseCase(get()) }
    factory { ScratchUseCase(get(), get<DispatcherProvider>().io) }
    factory { ActivateUseCase(get(), get<DispatcherProvider>().io) }
}
