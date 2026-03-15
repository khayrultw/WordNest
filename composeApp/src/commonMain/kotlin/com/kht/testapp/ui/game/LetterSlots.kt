package com.kht.testapp.ui.game

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.kht.testapp.ui.theme.CorrectGreen
import com.kht.testapp.ui.theme.SlotBorder
import com.kht.testapp.ui.theme.WrongRed

/**
 * Renders a row of letter slots (empty boxes) for the current word.
 *
 * - Empty slots show a subtle border
 * - Filled slots show the letter in bold
 * - Tapping a filled slot removes the letter
 * - All slots flash green on correct answer
 * - All slots shake + flash red on wrong complete answer
 */
@Composable
fun LetterSlots(
    slots: List<Char?>,
    isCorrect: Boolean,
    isWrongComplete: Boolean,
    onSlotTapped: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    // Horizontal shake animation for wrong answer
    val shakeOffset by animateFloatAsState(
        targetValue = if (isWrongComplete) 12f else 0f,
        animationSpec = if (isWrongComplete) {
            spring(
                dampingRatio = Spring.DampingRatioHighBouncy,
                stiffness = Spring.StiffnessHigh,
            )
        } else {
            tween(durationMillis = 100)
        },
        label = "slotShake",
    )

    Row(
        modifier = modifier.graphicsLayer {
            translationX = if (isWrongComplete) shakeOffset else 0f
        },
        horizontalArrangement = Arrangement.Center,
    ) {
        slots.forEachIndexed { index, letter ->
            val borderColor by animateColorAsState(
                targetValue = when {
                    isCorrect -> CorrectGreen
                    isWrongComplete -> WrongRed
                    letter != null -> MaterialTheme.colorScheme.primary
                    else -> SlotBorder
                },
                animationSpec = tween(durationMillis = 200),
                label = "slotBorder",
            )

            val backgroundColor by animateColorAsState(
                targetValue = when {
                    isCorrect -> CorrectGreen.copy(alpha = 0.15f)
                    isWrongComplete -> WrongRed.copy(alpha = 0.1f)
                    else -> MaterialTheme.colorScheme.surface
                },
                animationSpec = tween(durationMillis = 200),
                label = "slotBg",
            )

            Card(
                modifier = Modifier
                    .size(56.dp)
                    .padding(3.dp)
                    .then(
                        if (letter != null && !isCorrect) {
                            Modifier.clickable { onSlotTapped(index) }
                        } else {
                            Modifier
                        }
                    ),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = backgroundColor),
                border = BorderStroke(2.dp, borderColor),
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center,
                ) {
                    if (letter != null) {
                        Text(
                            text = letter.toString(),
                            style = MaterialTheme.typography.titleLarge,
                            color = when {
                                isCorrect -> CorrectGreen
                                isWrongComplete -> WrongRed
                                else -> MaterialTheme.colorScheme.onSurface
                            },
                        )
                    }
                }
            }
        }
    }
}
