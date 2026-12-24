package com.ananth.keepproof

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import com.ananth.keepproof.feature.ScreenTags
import com.ananth.keepproof.navigation.NavigationState
import com.ananth.keepproof.navigation.Navigator
import com.ananth.keepproof.navigation.ProductDetailKey
import com.ananth.keepproof.navigation.TopLevelDestination
import com.ananth.keepproof.navigation.tabTag
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class NavigationUiTest : PlatformTest() {

    private val navigator = Navigator(NavigationState.create())

    private fun androidx.compose.ui.test.ComposeUiTest.showApp(isLocked: Boolean = false) {
        setContent { KeepProofApp(navigator = navigator, isLocked = isLocked, onUnlockRequest = {}) }
    }

    @Test
    fun startsOnProducts() = runComposeUiTest {
        showApp()
        onNodeWithTag(ScreenTags.Products).assertIsDisplayed()
        onNodeWithTag(tabTag(TopLevelDestination.Products)).assertIsSelected()
    }

    @Test
    fun bottomBarSwitchesBetweenTopLevelDestinations() = runComposeUiTest {
        showApp()
        val expected = mapOf(
            TopLevelDestination.Warranties to ScreenTags.Warranties,
            TopLevelDestination.Receipts to ScreenTags.Receipts,
            TopLevelDestination.Settings to ScreenTags.Settings,
            TopLevelDestination.Products to ScreenTags.Products,
        )
        expected.forEach { (destination, screenTag) ->
            onNodeWithTag(tabTag(destination)).performClick()
            onNodeWithTag(screenTag).assertIsDisplayed()
            onNodeWithTag(tabTag(destination)).assertIsSelected()
        }
    }

    @Test
    fun tabRetainsItsBackStackWhenSwitchingTabs() = runComposeUiTest {
        showApp()
        runOnIdle { navigator.navigate(ProductDetailKey(3)) }
        onNodeWithTag(ScreenTags.ProductDetail).assertIsDisplayed()

        onNodeWithTag(tabTag(TopLevelDestination.Warranties)).performClick()
        onNodeWithTag(ScreenTags.Warranties).assertIsDisplayed()

        onNodeWithTag(tabTag(TopLevelDestination.Products)).performClick()
        onNodeWithTag(ScreenTags.ProductDetail).assertIsDisplayed()
    }

    @Test
    fun backButtonReturnsToPreviousScreen() = runComposeUiTest {
        showApp()
        runOnIdle { navigator.navigate(ProductDetailKey(3)) }
        onNodeWithContentDescription("Back").performClick()
        onNodeWithTag(ScreenTags.Products).assertIsDisplayed()
    }

    @Test
    fun backFromAnotherTabRootReturnsToProducts() = runComposeUiTest {
        showApp()
        onNodeWithTag(tabTag(TopLevelDestination.Receipts)).performClick()
        onNodeWithTag(ScreenTags.Receipts).assertIsDisplayed()

        runOnIdle { navigator.goBack() }
        onNodeWithTag(ScreenTags.Products).assertIsDisplayed()
        onNodeWithTag(tabTag(TopLevelDestination.Products)).assertIsSelected()
        assertEquals(TopLevelDestination.Products, navigator.state.topLevelDestination)
    }
}
