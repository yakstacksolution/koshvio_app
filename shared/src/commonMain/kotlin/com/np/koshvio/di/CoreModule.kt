package com.np.koshvio.di

import com.np.koshvio.core.config.AppConfig
import com.np.koshvio.core.network.HttpClientFactory
import org.koin.dsl.module

/** App-wide singletons that are not tied to a single feature (HTTP client, settings, etc.). */
val coreModule = module {
    single { AppConfig.Default }
    single { HttpClientFactory.create(get()) }
}
