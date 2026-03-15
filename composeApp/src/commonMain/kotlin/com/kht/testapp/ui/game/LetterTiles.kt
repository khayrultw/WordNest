package com.kht.testapp.ui.game

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kht.testapp.domain.LetterTile
import com.kht.testapp.ui.theme.TileSurface

/**
 * Renders shuffled letter tiles that the child taps to place into slots.
 *
 * - Each tile is a rounded, slightly raised card with a large bold letter
 * - Tiles flow in a horizontal row; wraps to 2 rows for 6–7 letter words
 * - Placed tiles disappear (animated fade/scale out)
 * - Tapping an available tile triggers onTileTapped
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LetterTiles(
    tiles: List<LetterTile>,
    onTileTapped: (LetterTile) -> Unit,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalArrangement = Arrangement.Center,
        maxItemsInEachRow = 5, // Wraps to 2 rows for 6+ tiles
    ) {
        tiles.forEach { tile ->
            AnimatedVisibility(
                visible = !tile.isPlaced,
                enter = fadeIn() + scaleIn(),
                exit = fadeOut() + scaleOut(),
            ) {
                Card(
                    modifier = Modifier
                        .size(64.dp)
                        .padding(4.dp)
                        .clickable { onTileTapped(tile) },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = TileSurface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = tile.letter.toString(),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
            }
        }
    }
}
