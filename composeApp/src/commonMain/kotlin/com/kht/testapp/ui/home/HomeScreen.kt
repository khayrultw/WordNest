package com.kht.testapp.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kht.testapp.ui.theme.PointsGold
import com.kht.testapp.ui.theme.CorrectGreen

@Composable
fun HomeScreen(
    onNavigateToGame: () -> Unit = {},
    onNavigateToSettings: () -> Unit = {},
    onNavigateToProgress: () -> Unit = {},
) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Points counter placeholder
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = PointsGold.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(16.dp),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "🪙 0 points",
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        text = "🏆 Trophy Shelf",
                        style = MaterialTheme.typography.titleSmall,
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // App title
            Text(
                text = "WordNest",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary,
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Tap a category to start!",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Category cards placeholder — 2-column grid
            val categories = listOf("🐾 Animals", "🍎 Food", "🎨 Colors", "🦴 Body", "🏠 Home", "🌿 Nature")
            val chunked = categories.chunked(2)

            chunked.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    row.forEach { category ->
                        Card(
                            modifier = Modifier
                                .weight(1f)
                                .height(100.dp),
                            onClick = onNavigateToGame,
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            ),
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = category,
                                    style = MaterialTheme.typography.headlineMedium,
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            Spacer(modifier = Modifier.weight(1f))

            // Bottom navigation row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedButton(
                    onClick = onNavigateToSettings,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Text("🔒 Settings")
                }
                Button(
                    onClick = onNavigateToGame,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen),
                ) {
                    Text("▶ Play")
                }
            }
        }
    }
}

