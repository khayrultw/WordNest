package com.kht.testapp

import android.app.Application
import com.kht.testapp.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class WordNestApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@WordNestApplication)
            modules(appModule)
        }
    }
}

