package com.kht.testapp.di

import org.koin.core.context.startKoin
import org.koin.core.KoinApplication

/**
 * Shared Koin initialization. Called once from each platform entry point.
 */
fun initKoin(): KoinApplication {
    return startKoin {
        modules(appModule, platformModule())
    }
}

