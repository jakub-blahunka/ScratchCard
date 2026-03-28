package com.jbsoft.scratchcard.di

import android.app.Application
import androidx.work.WorkManager
import com.jbsoft.scratchcard.presentation.activation.ActivationViewModel
import com.jbsoft.scratchcard.presentation.home.HomeViewModel
import com.jbsoft.scratchcard.presentation.scratch.ScratchViewModel
import com.jbsoft.scratchcard.worker.ActivateWorker
import org.koin.androidx.workmanager.dsl.worker
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single { WorkManager.getInstance(get<Application>()) }

    viewModelOf(::ActivationViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::ScratchViewModel)

    worker { ActivateWorker(get(), get()) }
}
