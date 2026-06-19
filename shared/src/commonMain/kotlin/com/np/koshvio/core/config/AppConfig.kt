package com.np.koshvio.core.config

/** Runtime-independent configuration shared by Android and iOS. */
data class AppConfig(
    val apiBaseUrl: String,
) {
    companion object {
        val Default = AppConfig(apiBaseUrl = "https://fakestoreapi.com")
    }
}
