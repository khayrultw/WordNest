package com.kht.testapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kht.testapp.ui.game.GameScreen
import com.kht.testapp.ui.home.HomeScreen
import com.kht.testapp.ui.navigation.*
import com.kht.testapp.ui.progress.ProgressScreen
import com.kht.testapp.ui.reward.RewardScreen
import com.kht.testapp.ui.settings.SettingsScreen
import com.kht.testapp.ui.theme.WordNestTheme

@Composable
fun App() {
    WordNestTheme {
        val navController = rememberNavController()

        NavHost(
            navController = navController,
            startDestination = HomeRoute,
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
        ) {
            composable<HomeRoute> {
                HomeScreen(
                    onNavigateToGame = { navController.navigate(GameRoute) },
                    onNavigateToSettings = { navController.navigate(SettingsRoute) },
                    onNavigateToProgress = { navController.navigate(ProgressRoute) },
                )
            }

            composable<GameRoute> {
                GameScreen(
                    onNavigateBack = { navController.popBackStack() },
                )
            }

            composable<RewardRoute> {
                RewardScreen(
                    onRewardCollected = { navController.popBackStack() },
                )
            }

            composable<SettingsRoute> {
                SettingsScreen(
                    onNavigateBack = { navController.popBackStack() },
                    onNavigateToProgress = { navController.navigate(ProgressRoute) },
                )
            }

            composable<ProgressRoute> {
                ProgressScreen(
                    onNavigateBack = { navController.popBackStack() },
                )
            }
        }
    }
}