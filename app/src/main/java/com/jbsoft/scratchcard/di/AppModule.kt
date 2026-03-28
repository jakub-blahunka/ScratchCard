package com.jbsoft.scratchcard.di

import com.jbsoft.scratchcard.presentation.home.HomeViewModel
import com.jbsoft.scratchcard.presentation.scratch.ScratchViewModel
import com.jbsoft.scratchcard.presentation.activation.ActivationViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    viewModelOf(::HomeViewModel)
    viewModelOf(::ScratchViewModel)
    viewModelOf(::ActivationViewModel)
}
