package com.kht.testapp.di

import com.kht.testapp.util.AndroidAudioPlayer
import com.kht.testapp.util.AudioPlayer
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<AudioPlayer> { AndroidAudioPlayer(androidContext()) }
}

