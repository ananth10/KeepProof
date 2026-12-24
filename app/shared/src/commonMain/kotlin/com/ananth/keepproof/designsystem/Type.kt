package com.ananth.keepproof.designsystem

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontWeight

private val baseline = Typography()

internal val KeepProofTypography: Typography = baseline.copy(
    headlineLarge = baseline.headlineLarge.copy(fontWeight = FontWeight.SemiBold),
    headlineMedium = baseline.headlineMedium.copy(fontWeight = FontWeight.SemiBold),
    headlineSmall = baseline.headlineSmall.copy(fontWeight = FontWeight.SemiBold),
    titleLarge = baseline.titleLarge.copy(fontWeight = FontWeight.SemiBold),
    titleMedium = baseline.titleMedium.copy(fontWeight = FontWeight.SemiBold),
    labelLarge = baseline.labelLarge.copy(fontWeight = FontWeight.SemiBold),
)
