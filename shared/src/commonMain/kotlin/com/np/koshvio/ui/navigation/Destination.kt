package com.np.koshvio.ui.navigation

import kotlinx.serialization.Serializable

/**
 * Type-safe navigation graph. Each destination is a `@Serializable` route, so arguments are
 * passed as strongly-typed values instead of stringly-typed paths.
 */
sealed interface Destination {

    @Serializable
    data object Splash : Destination

    @Serializable
    data object ProductList : Destination

    @Serializable
    data class ProductDetail(val productId: Int) : Destination
}
