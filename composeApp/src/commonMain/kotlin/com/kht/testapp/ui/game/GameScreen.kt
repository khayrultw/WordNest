package com.kht.testapp.ui.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kht.testapp.ui.theme.CorrectGreen
import com.kht.testapp.ui.theme.PointsGold
import org.koin.compose.viewmodel.koinViewModel

/**
 * Main game screen — assembles PictureCard, LetterSlots, LetterTiles,
 * progress dots, points counter, speaker button, and celebration overlay.
 *
 * Wired to GameViewModel via Koin.
 */
@Composable
fun GameScreen(
    onNavigateBack: () -> Unit = {},
    category: String = "animals",
    viewModel: GameViewModel = koinViewModel(),
) {
    val state by viewModel.uiState.collectAsState()

    // Start session when screen appears
    LaunchedEffect(category) {
        viewModel.startSession(category)
    }

    Scaffold { paddingValues ->
        if (state.isLoading) {
            // Loading state
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        } else if (state.isSessionComplete) {
            // Session complete state
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "⭐",
                    style = MaterialTheme.typography.displayLarge,
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Session Complete!",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "You practised ${state.wordsCompletedThisSession} words!",
                    style = MaterialTheme.typography.headlineMedium,
                )
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = onNavigateBack,
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen),
                ) {
                    Text(
                        text = "🏠 Home",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        } else {
            // Active game state — use Box for layering game content + celebration overlay
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
            ) {
                // === Game content layer ===
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // === Top bar: points counter + speaker icon ===
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        // Points counter placeholder
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = PointsGold.copy(alpha = 0.2f)
                            ),
                            shape = RoundedCornerShape(12.dp),
                        ) {
                            Text(
                                text = "🪙 0",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            )
                        }

                        // Speaker icon — replays word audio via TTS
                        IconButton(onClick = { viewModel.replayWordAudio() }) {
                            Text("🔊", style = MaterialTheme.typography.headlineMedium)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // === Picture card ===
                    state.currentWord?.let { word ->
                        PictureCard(
                            wordText = word.text,
                            imagePath = word.imagePath,
                            isCorrect = state.isCorrect,
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))

                    // === Letter slots ===
                    LetterSlots(
                        slots = state.slots,
                        isCorrect = state.isCorrect,
                        isWrongComplete = state.isWrongComplete,
                        onSlotTapped = { index -> viewModel.removeLetter(index) },
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    // === Letter tiles ===
                    LetterTiles(
                        tiles = state.letterTiles,
                        onTileTapped = { tile -> viewModel.placeLetter(tile) },
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    // === Progress dots ===
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        repeat(state.sessionSize) { index ->
                            Text(
                                text = if (index < state.wordsCompletedThisSession) "●" else "○",
                                style = MaterialTheme.typography.bodyLarge,
                                color = if (index < state.wordsCompletedThisSession)
                                    CorrectGreen
                                else
                                    MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                                modifier = Modifier.padding(horizontal = 3.dp),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // === Back button ===
                    OutlinedButton(
                        onClick = onNavigateBack,
                        shape = RoundedCornerShape(16.dp),
                    ) {
                        Text("← Back to Home")
                    }
                }

                // === Celebration overlay layer (confetti) ===
                AnimatedVisibility(
                    visible = state.showCelebration,
                    enter = fadeIn(),
                    exit = fadeOut(),
                ) {
                    CelebrationOverlay(
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        }
    }
}
