package com.kht.testapp.di

import com.kht.testapp.util.IosAudioPlayer
import com.kht.testapp.util.AudioPlayer
import org.koin.core.module.Module
import org.koin.dsl.module

actual fun platformModule(): Module = module {
    single<AudioPlayer> { IosAudioPlayer() }
}

