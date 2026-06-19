package com.np.koshvio

import androidx.compose.runtime.Composable
import com.np.koshvio.ui.navigation.AppNavHost
import com.np.koshvio.ui.theme.AppTheme
import androidx.compose.ui.tooling.preview.Preview

/**
 * Shared application root. Koin is started by each platform entry point before this is shown
 * (Android: [HamroKarobarApplication]; iOS: `MainViewController`).
 */
@Composable
@Preview
fun App() {
    AppTheme {
        AppNavHost()
    }
}
