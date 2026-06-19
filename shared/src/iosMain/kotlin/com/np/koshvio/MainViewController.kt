package com.np.koshvio

import androidx.compose.ui.window.ComposeUIViewController
import com.np.koshvio.di.initKoinIos

fun MainViewController() = ComposeUIViewController(
    configure = { initKoinIos() },
) { App() }
