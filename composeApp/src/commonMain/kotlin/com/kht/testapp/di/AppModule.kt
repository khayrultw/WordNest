package com.kht.testapp.di

import com.kht.testapp.data.PointsStore
import com.kht.testapp.data.ProgressStore
import com.kht.testapp.data.WordRepository
import com.kht.testapp.domain.GameEngine
import com.kht.testapp.domain.LevelManager
import com.kht.testapp.domain.PointsEngine
import com.kht.testapp.domain.RepetitionEngine
import com.kht.testapp.domain.RewardManager
import com.kht.testapp.ui.game.GameViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * Main Koin dependency injection module for WordNest.
 */
val appModule = module {
    // Data layer
    singleOf(::WordRepository)
    singleOf(::ProgressStore)
    singleOf(::PointsStore)

    // Domain layer
    singleOf(::GameEngine)
    singleOf(::LevelManager)
    singleOf(::PointsEngine)
    singleOf(::RepetitionEngine)
    singleOf(::RewardManager)

    // ViewModels
    viewModelOf(::GameViewModel)
}
