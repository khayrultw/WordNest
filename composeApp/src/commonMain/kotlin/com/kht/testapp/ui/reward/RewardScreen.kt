package com.kht.testapp.ui.reward

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kht.testapp.ui.theme.CorrectGreen
import com.kht.testapp.ui.theme.TrophyGold

@Composable
fun RewardScreen(
    onRewardCollected: () -> Unit = {},
) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            // Trophy icon
            Text(
                text = "🏆",
                style = MaterialTheme.typography.displayLarge,
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "You did it!",
                style = MaterialTheme.typography.displayMedium,
                color = TrophyGold,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Go find Mum / Dad!",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Collect reward button
            Button(
                onClick = onRewardCollected,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CorrectGreen),
            ) {
                Text(
                    text = "✓ I got my reward!",
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}

