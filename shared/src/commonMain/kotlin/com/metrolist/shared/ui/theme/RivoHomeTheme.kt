@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package com.metrolist.shared.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** RIVO brand palette: black, white and a purple accent. */
object RivoPalette {
    val Black = Color(0xFF050508)
    val White = Color(0xFFFFFFFF)
    val Purple = Color(0xFF8B5CF6)
    val PurpleLight = Color(0xFFB9A2FF)
    val PurpleDeep = Color(0xFF4C1D95)
}

private val RivoDarkColorScheme =
    darkColorScheme(
        primary = RivoPalette.PurpleLight,
        onPrimary = RivoPalette.Black,
        primaryContainer = Color(0xFF3B2A6B),
        onPrimaryContainer = RivoPalette.White,
        secondary = RivoPalette.Purple,
        onSecondary = RivoPalette.White,
        secondaryContainer = Color(0xFF2A2145),
        onSecondaryContainer = RivoPalette.White,
        tertiary = Color(0xFFD0BCFF),
        onTertiary = RivoPalette.Black,
        background = RivoPalette.Black,
        onBackground = RivoPalette.White,
        surface = RivoPalette.Black,
        onSurface = RivoPalette.White,
        surfaceVariant = Color(0xFF1B1826),
        onSurfaceVariant = Color(0xFFB8B3C7),
        surfaceContainerLowest = RivoPalette.Black,
        surfaceContainerLow = Color(0xFF0B0A12),
        surfaceContainer = Color(0xFF14111F),
        surfaceContainerHigh = Color(0xFF1B1728),
        surfaceContainerHighest = Color(0xFF241F34),
        outline = Color(0xFF7A7590),
        outlineVariant = Color(0xFF332E47),
        error = Color(0xFFCF6679),
        onError = RivoPalette.Black,
    )

/**
 * Applies the RIVO dark scheme to its content only. Shapes, typography and motion are inherited
 * from the surrounding theme, so components keep their behavior and only their colors change.
 */
@Composable
fun RivoHomeTheme(content: @Composable () -> Unit) {
    MaterialExpressiveTheme(
        colorScheme = RivoDarkColorScheme,
        motionScheme = MaterialTheme.motionScheme,
        shapes = MaterialTheme.shapes,
        typography = MaterialTheme.typography,
    ) {
        CompositionLocalProvider(LocalContentColor provides RivoDarkColorScheme.onSurface, content = content)
    }
}

/** Black canvas with two soft purple glows that sit behind scrolling content. */
fun Modifier.rivoAmbientBackground(): Modifier =
    background(RivoPalette.Black).drawBehind {
        drawRect(
            Brush.radialGradient(
                colors = listOf(RivoPalette.Purple.copy(alpha = 0.26f), Color.Transparent),
                center = Offset(size.width * 0.9f, 0f),
                radius = size.maxDimension * 0.6f,
            ),
        )
        drawRect(
            Brush.radialGradient(
                colors = listOf(RivoPalette.PurpleDeep.copy(alpha = 0.30f), Color.Transparent),
                center = Offset(0f, size.height * 0.6f),
                radius = size.maxDimension * 0.55f,
            ),
        )
    }

/**
 * Translucent glass surface: a faint white gradient fill with a light-catching hairline border.
 * [accent] tints the border, for example to mark the item that is playing.
 */
fun Modifier.rivoGlass(
    shape: Shape,
    accent: Color = Color.Transparent,
): Modifier =
    clip(shape)
        .background(
            Brush.verticalGradient(
                listOf(Color.White.copy(alpha = 0.10f), Color.White.copy(alpha = 0.04f)),
            ),
        ).border(
            width = 1.dp,
            brush =
                Brush.linearGradient(
                    listOf(
                        Color.White.copy(alpha = 0.28f),
                        RivoPalette.Purple.copy(alpha = 0.20f),
                        Color.White.copy(alpha = 0.06f),
                    ),
                ),
            shape = shape,
        ).border(width = 1.dp, color = accent, shape = shape)
