package com.ananth.keepproof.designsystem

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

internal object KeepProofPalette {
    val Teal10 = Color(0xFF00201C)
    val Teal20 = Color(0xFF003731)
    val Teal30 = Color(0xFF005048)
    val Teal40 = Color(0xFF006A60)
    val Teal80 = Color(0xFF53DBC9)
    val Teal90 = Color(0xFF74F8E5)

    val Slate10 = Color(0xFF051F23)
    val Slate20 = Color(0xFF1C3438)
    val Slate30 = Color(0xFF334B4F)
    val Slate40 = Color(0xFF4A6267)
    val Slate80 = Color(0xFFB1CBD0)
    val Slate90 = Color(0xFFCCE7EC)

    val Amber10 = Color(0xFF2A1800)
    val Amber20 = Color(0xFF462A00)
    val Amber30 = Color(0xFF643F00)
    val Amber40 = Color(0xFF845400)
    val Amber80 = Color(0xFFFFB95C)
    val Amber90 = Color(0xFFFFDDB7)

    val Red10 = Color(0xFF410002)
    val Red20 = Color(0xFF690005)
    val Red30 = Color(0xFF93000A)
    val Red40 = Color(0xFFBA1A1A)
    val Red80 = Color(0xFFFFB4AB)
    val Red90 = Color(0xFFFFDAD6)

    val Neutral6 = Color(0xFF0F1412)
    val Neutral10 = Color(0xFF191C1B)
    val Neutral12 = Color(0xFF1B211F)
    val Neutral17 = Color(0xFF252B29)
    val Neutral22 = Color(0xFF303634)
    val Neutral90 = Color(0xFFE0E3E1)
    val Neutral92 = Color(0xFFE4E9E6)
    val Neutral94 = Color(0xFFEAEFEC)
    val Neutral96 = Color(0xFFF0F5F2)
    val Neutral98 = Color(0xFFF7FAF8)

    val NeutralVariant30 = Color(0xFF3F4947)
    val NeutralVariant50 = Color(0xFF6F7977)
    val NeutralVariant60 = Color(0xFF899391)
    val NeutralVariant80 = Color(0xFFBEC9C6)
    val NeutralVariant90 = Color(0xFFDAE5E2)
}

internal val KeepProofLightColorScheme: ColorScheme = with(KeepProofPalette) {
    lightColorScheme(
        primary = Teal40,
        onPrimary = Color.White,
        primaryContainer = Teal90,
        onPrimaryContainer = Teal10,
        secondary = Slate40,
        onSecondary = Color.White,
        secondaryContainer = Slate90,
        onSecondaryContainer = Slate10,
        tertiary = Amber40,
        onTertiary = Color.White,
        tertiaryContainer = Amber90,
        onTertiaryContainer = Amber10,
        error = Red40,
        onError = Color.White,
        errorContainer = Red90,
        onErrorContainer = Red10,
        background = Neutral98,
        onBackground = Neutral10,
        surface = Neutral98,
        onSurface = Neutral10,
        surfaceVariant = NeutralVariant90,
        onSurfaceVariant = NeutralVariant30,
        surfaceContainerLowest = Color.White,
        surfaceContainerLow = Neutral96,
        surfaceContainer = Neutral94,
        surfaceContainerHigh = Neutral92,
        surfaceContainerHighest = Neutral90,
        outline = NeutralVariant50,
        outlineVariant = NeutralVariant80,
    )
}

internal val KeepProofDarkColorScheme: ColorScheme = with(KeepProofPalette) {
    darkColorScheme(
        primary = Teal80,
        onPrimary = Teal20,
        primaryContainer = Teal30,
        onPrimaryContainer = Teal90,
        secondary = Slate80,
        onSecondary = Slate20,
        secondaryContainer = Slate30,
        onSecondaryContainer = Slate90,
        tertiary = Amber80,
        onTertiary = Amber20,
        tertiaryContainer = Amber30,
        onTertiaryContainer = Amber90,
        error = Red80,
        onError = Red20,
        errorContainer = Red30,
        onErrorContainer = Red90,
        background = Neutral6,
        onBackground = Neutral90,
        surface = Neutral6,
        onSurface = Neutral90,
        surfaceVariant = NeutralVariant30,
        onSurfaceVariant = NeutralVariant80,
        surfaceContainerLowest = Color(0xFF0A0F0D),
        surfaceContainerLow = Neutral10,
        surfaceContainer = Neutral12,
        surfaceContainerHigh = Neutral17,
        surfaceContainerHighest = Neutral22,
        outline = NeutralVariant60,
        outlineVariant = NeutralVariant30,
    )
}
