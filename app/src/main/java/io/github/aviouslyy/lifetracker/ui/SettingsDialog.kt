package io.github.aviouslyy.lifetracker.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.aviouslyy.lifetracker.GameState
import io.github.aviouslyy.lifetracker.Orientation
import io.github.aviouslyy.lifetracker.TapOrientation

/**
 * Settings that change how the app is laid out and played, opened from the cog in the game menu.
 * Every choice takes effect at once and keeps the current game going.
 */
@Composable
fun SettingsDialog(state: GameState, onDismiss: () -> Unit) {
    val landscape = isLandscape()
    val optionStyle = LabelStyle.copy(fontSize = 14.sp, letterSpacing = 0.3.sp)
    // Only two players can choose how they sit; more always use two facing rows.
    val twoPlayers = state.playerCount == 2

    BrandDialog(onDismiss = onDismiss) {
        BrandSurface {
            Column(
                Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(if (landscape) 20.dp else 24.dp),
                verticalArrangement = Arrangement.spacedBy(if (landscape) 16.dp else 20.dp),
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.weight(1f)) {
                        Text("SETTINGS", color = TextSecondary, style = LabelStyle)
                    }
                    RoundIconButton(onClick = onDismiss) {
                        Icon(Icons.Rounded.Close, contentDescription = "Close settings", tint = Color.White, modifier = Modifier.size(22.dp))
                    }
                }
                HorizontalDivider(color = Hairline)

                Labeled("Orientation") {
                    Segmented(
                        options = Orientation.entries,
                        selected = state.orientation,
                        onSelect = state::changeOrientation,
                        label = { it.label },
                        textStyle = optionStyle,
                        enabled = twoPlayers,
                    )
                    if (!twoPlayers) {
                        Text("Only for 2-player games.", color = TextSecondary, fontSize = 13.sp)
                    }
                }

                Labeled("Tap orientation") {
                    Segmented(
                        options = TapOrientation.entries,
                        selected = state.tapOrientation,
                        onSelect = state::changeTapOrientation,
                        label = { it.label },
                        textStyle = optionStyle,
                    )
                    Text(
                        when (state.tapOrientation) {
                            TapOrientation.Portrait -> "Tap the top of a panel to gain life, the bottom to lose it."
                            TapOrientation.Landscape -> "Tap the right of a panel to gain life, the left to lose it."
                        },
                        color = TextSecondary,
                        fontSize = 13.sp,
                    )
                }
            }
        }
    }
}
