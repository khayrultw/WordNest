package com.kht.testapp.ui.game

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import kotlin.math.sin
import kotlin.random.Random

/**
 * Data for a single confetti particle.
 */
private data class ConfettiParticle(
    val startX: Float,     // Fraction of screen width (0–1)
    val startY: Float,     // Start above screen (-0.1 to 0)
    val speed: Float,      // Fall speed multiplier (0.5–1.5)
    val wobblePhase: Float, // Phase offset for horizontal wobble
    val wobbleAmp: Float,  // Amplitude of horizontal wobble in dp
    val width: Float,      // Particle width
    val height: Float,     // Particle height
    val color: Color,      // Particle colour
    val rotation: Float,   // Rotation speed multiplier
)

/** Bright, child-friendly confetti colours */
private val confettiColors = listOf(
    Color(0xFFFF6B6B), // Red
    Color(0xFFFFD93D), // Yellow
    Color(0xFF6BCB77), // Green
    Color(0xFF4D96FF), // Blue
    Color(0xFFFF9F45), // Orange
    Color(0xFFC77DFF), // Purple
    Color(0xFFFF6B9D), // Pink
    Color(0xFF00D2FF), // Cyan
)

/**
 * Generates a list of random confetti particles.
 */
private fun generateParticles(count: Int): List<ConfettiParticle> {
    return List(count) {
        ConfettiParticle(
            startX = Random.nextFloat(),
            startY = Random.nextFloat() * -0.2f - 0.05f, // Start above screen
            speed = 0.6f + Random.nextFloat() * 0.9f,
            wobblePhase = Random.nextFloat() * 6.28f,
            wobbleAmp = 15f + Random.nextFloat() * 25f,
            width = 6f + Random.nextFloat() * 10f,
            height = 6f + Random.nextFloat() * 14f,
            color = confettiColors[Random.nextInt(confettiColors.size)],
            rotation = 1f + Random.nextFloat() * 3f,
        )
    }
}

/**
 * Celebration overlay that shows confetti particles raining down.
 *
 * Uses a Compose Canvas animation — no external library needed.
 * The animation runs for ~1.5 seconds and particles fade out near the end.
 */
@Composable
fun CelebrationOverlay(
    modifier: Modifier = Modifier,
) {
    val particles = remember { generateParticles(60) }
    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1500),
        )
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val canvasWidth = size.width
        val canvasHeight = size.height

        particles.forEach { particle ->
            val p = progress.value

            // Vertical position: fall from above screen to below
            val y = (particle.startY + p * 1.3f * particle.speed) * canvasHeight

            // Horizontal position: wobble side to side
            val wobble = sin((p * 8f * particle.rotation) + particle.wobblePhase) * particle.wobbleAmp
            val x = particle.startX * canvasWidth + wobble

            // Fade out in the last 30% of animation
            val alpha = if (p > 0.7f) {
                1f - ((p - 0.7f) / 0.3f)
            } else {
                1f
            }.coerceIn(0f, 1f)

            // Only draw if on screen
            if (y > -20f && y < canvasHeight + 20f) {
                drawRect(
                    color = particle.color.copy(alpha = alpha),
                    topLeft = Offset(x, y),
                    size = Size(particle.width, particle.height),
                )
            }
        }
    }
}
