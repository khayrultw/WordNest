package com.kht.testapp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.kht.testapp.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "WordNest",
        ) {
            App()
        }
    }
}