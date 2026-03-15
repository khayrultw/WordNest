package com.kht.testapp

import androidx.compose.ui.window.ComposeUIViewController
import com.kht.testapp.di.initKoin

fun MainViewController() = ComposeUIViewController(
    configure = { initKoin() }
) { App() }
