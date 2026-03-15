package com.kht.testapp.ui.game

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.kht.testapp.ui.theme.CorrectGreen

/**
 * Displays the picture for the current word.
 *
 * Shows a large rounded card with a placeholder emoji/text representation.
 * Animates with a bounce when isCorrect flips to true.
 *
 * TODO: Sprint 3 — Load actual image from bundled drawable resources using painterResource
 */
@Composable
fun PictureCard(
    wordText: String,
    imagePath: String,
    isCorrect: Boolean,
    modifier: Modifier = Modifier,
) {
    // Bounce animation when correct
    val scale by animateFloatAsState(
        targetValue = if (isCorrect) 1.08f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow,
        ),
        label = "pictureCardBounce",
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
            .scale(scale),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isCorrect) CorrectGreen.copy(alpha = 0.15f)
            else MaterialTheme.colorScheme.primaryContainer,
        ),
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            // Placeholder: show word text as large emoji-style until real images are added
            // In Sprint 3, replace with: Image(painterResource(Res.drawable.<imagePath>), ...)
            Text(
                text = wordText,
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                textAlign = TextAlign.Center,
            )
        }
    }
}
