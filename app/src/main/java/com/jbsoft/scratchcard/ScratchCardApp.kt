package com.jbsoft.scratchcard

import android.app.Application
import com.jbsoft.scratchcard.data.di.dataModule
import com.jbsoft.scratchcard.di.appModule
import com.jbsoft.scratchcard.domain.di.domainModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class ScratchCardApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@ScratchCardApp)
            modules(domainModule, dataModule, appModule)
        }
    }
}
