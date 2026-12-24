package com.ananth.keepproof.designsystem

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

@Composable
fun KeepProofTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(LocalKeepProofSpacing provides KeepProofSpacing()) {
        MaterialTheme(
            colorScheme = if (darkTheme) KeepProofDarkColorScheme else KeepProofLightColorScheme,
            typography = KeepProofTypography,
            shapes = KeepProofShapes,
            content = content,
        )
    }
}

/** Access point for KeepProof design tokens inside [KeepProofTheme]. */
object KeepProofTheme {
    val colors: ColorScheme
        @Composable @ReadOnlyComposable get() = MaterialTheme.colorScheme

    val typography: Typography
        @Composable @ReadOnlyComposable get() = MaterialTheme.typography

    val shapes: Shapes
        @Composable @ReadOnlyComposable get() = MaterialTheme.shapes

    val spacing: KeepProofSpacing
        @Composable @ReadOnlyComposable get() = LocalKeepProofSpacing.current
}
