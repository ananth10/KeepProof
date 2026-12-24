package com.ananth.keepproof

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import com.ananth.keepproof.feature.ScreenTags
import com.ananth.keepproof.navigation.NavigationState
import com.ananth.keepproof.navigation.Navigator
import com.ananth.keepproof.navigation.TopLevelDestination
import com.ananth.keepproof.navigation.tabTag
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class LockGateUiTest : PlatformTest() {

    @Test
    fun lockedAppHidesAllContent() = runComposeUiTest {
        setContent {
            KeepProofApp(navigator = Navigator(NavigationState.create()), isLocked = true, onUnlockRequest = {})
        }
        onNodeWithTag(ScreenTags.Lock).assertIsDisplayed()
        onNodeWithTag(ScreenTags.Products).assertDoesNotExist()
        onNodeWithTag(tabTag(TopLevelDestination.Products)).assertDoesNotExist()
    }

    @Test
    fun unlockButtonRequestsUnlock() = runComposeUiTest {
        var unlockRequests = 0
        setContent {
            KeepProofApp(
                navigator = Navigator(NavigationState.create()),
                isLocked = true,
                onUnlockRequest = { unlockRequests++ },
            )
        }
        onNodeWithText("Unlock").performClick()
        runOnIdle { assertEquals(1, unlockRequests) }
    }
}
