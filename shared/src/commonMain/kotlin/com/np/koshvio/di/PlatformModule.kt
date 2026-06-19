package com.np.koshvio.di

import org.koin.core.module.Module

/**
 * Provides platform-specific bindings (e.g. the Ktor [io.ktor.client.engine.HttpClientEngine],
 * platform settings, database drivers). Implemented per target in androidMain / iosMain.
 */
expect val platformModule: Module
