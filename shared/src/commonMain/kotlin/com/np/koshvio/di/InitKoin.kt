package com.np.koshvio.di

import com.np.koshvio.feature.products.di.productsModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

/**
 * Single entry point for starting Koin from every platform.
 * - Android: call from your `Application.onCreate`.
 * - iOS: call from `MainViewController` / app start (see `InitKoinIos`).
 */
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            platformModule,
            coreModule,
            productsModule,
        )
    }
}
