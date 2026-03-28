package com.jbsoft.scratchcard.data.di

import com.jbsoft.scratchcard.data.remote.O2ApiService
import com.jbsoft.scratchcard.data.repository.ScratchCardRepositoryImpl
import com.jbsoft.scratchcard.domain.repository.ScratchCardRepository
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {
    single {
        val interceptor = HttpLoggingInterceptor()
        interceptor.level = HttpLoggingInterceptor.Level.BODY
        OkHttpClient.Builder()
            .addInterceptor(interceptor)
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://api.o2.sk/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single { get<Retrofit>().create(O2ApiService::class.java) }

    single<ScratchCardRepository> { ScratchCardRepositoryImpl(get()) }
}
