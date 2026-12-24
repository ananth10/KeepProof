package com.ananth.keepproof

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import com.ananth.keepproof.designsystem.DesignSystemCatalog
import com.ananth.keepproof.designsystem.DesignSystemCatalogTag
import com.ananth.keepproof.designsystem.KeepProofDarkColorScheme
import com.ananth.keepproof.designsystem.KeepProofLightColorScheme
import com.ananth.keepproof.designsystem.KeepProofTheme
import com.ananth.keepproof.designsystem.sanitizeAmountInput
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.test.assertNull

@OptIn(ExperimentalTestApi::class)
class DesignSystemTest : PlatformTest() {

    @Test
    fun lightThemeUsesLightColorScheme() = runComposeUiTest {
        var colors: ColorScheme? = null
        setContent {
            KeepProofTheme(darkTheme = false) { colors = MaterialTheme.colorScheme }
        }
        waitForIdle()
        assertEquals(KeepProofLightColorScheme.primary, colors?.primary)
        assertEquals(KeepProofLightColorScheme.surface, colors?.surface)
    }

    @Test
    fun darkThemeUsesDarkColorScheme() = runComposeUiTest {
        var colors: ColorScheme? = null
        setContent {
            KeepProofTheme(darkTheme = true) { colors = MaterialTheme.colorScheme }
        }
        waitForIdle()
        assertEquals(KeepProofDarkColorScheme.primary, colors?.primary)
        assertEquals(KeepProofDarkColorScheme.surface, colors?.surface)
    }

    @Test
    fun lightAndDarkSchemesDiffer() {
        assertNotEquals(KeepProofLightColorScheme.surface, KeepProofDarkColorScheme.surface)
        assertNotEquals(KeepProofLightColorScheme.onSurface, KeepProofDarkColorScheme.onSurface)
    }

    @Test
    fun catalogRendersInLightTheme() = runComposeUiTest {
        setContent { DesignSystemCatalog(darkTheme = false) }
        assertCatalogRendered()
    }

    @Test
    fun catalogRendersInDarkTheme() = runComposeUiTest {
        setContent { DesignSystemCatalog(darkTheme = true) }
        assertCatalogRendered()
    }

    private fun androidx.compose.ui.test.ComposeUiTest.assertCatalogRendered() {
        onNodeWithTag(DesignSystemCatalogTag).assertIsDisplayed()
        onNodeWithText("Noise-cancelling headphones").assertIsDisplayed()
        onNodeWithText("Save").assertIsDisplayed()
        onNodeWithText("Cancel").assertIsDisplayed()
        onNodeWithText("Purchase date").assertIsDisplayed()
    }

    @Test
    fun amountInputAcceptsDecimalsAndRejectsInvalidText() {
        assertEquals("12", sanitizeAmountInput("12"))
        assertEquals("12.5", sanitizeAmountInput("12,5"))
        assertEquals("12.50", sanitizeAmountInput("12.50"))
        assertEquals("", sanitizeAmountInput(""))
        assertNull(sanitizeAmountInput("12.505"))
        assertNull(sanitizeAmountInput("1.2.3"))
        assertNull(sanitizeAmountInput("12a"))
        assertNull(sanitizeAmountInput("-5"))
    }
}
