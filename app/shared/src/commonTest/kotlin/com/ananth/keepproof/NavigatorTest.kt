package com.ananth.keepproof

import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.decodeFromSavedState
import androidx.savedstate.serialization.encodeToSavedState
import androidx.navigation3.runtime.serialization.NavBackStackSerializer
import com.ananth.keepproof.navigation.KeepProofSavedStateConfiguration
import com.ananth.keepproof.navigation.NavigationState
import com.ananth.keepproof.navigation.Navigator
import com.ananth.keepproof.navigation.ProductDetailKey
import com.ananth.keepproof.navigation.ProductsKey
import com.ananth.keepproof.navigation.ReceiptsKey
import com.ananth.keepproof.navigation.SettingsKey
import com.ananth.keepproof.navigation.TopLevelDestination
import com.ananth.keepproof.navigation.WarrantiesKey
import kotlinx.serialization.PolymorphicSerializer
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class NavigatorTest {

    private val state = NavigationState.create()
    private val navigator = Navigator(state)

    @Test
    fun startsOnProducts() {
        assertEquals(TopLevelDestination.Products, state.topLevelDestination)
        assertEquals(ProductsKey, state.currentKey)
    }

    @Test
    fun navigatingToTopLevelKeySwitchesTab() {
        navigator.navigate(WarrantiesKey)
        assertEquals(TopLevelDestination.Warranties, state.topLevelDestination)
        assertEquals(listOf(TopLevelDestination.Products, TopLevelDestination.Warranties), state.activeDestinations)
    }

    @Test
    fun eachTabKeepsItsOwnBackStack() {
        navigator.navigate(ProductDetailKey(7))
        navigator.selectTab(TopLevelDestination.Receipts)
        assertEquals(ReceiptsKey, state.currentKey)

        navigator.selectTab(TopLevelDestination.Products)
        assertEquals(ProductDetailKey(7), state.currentKey)
        assertEquals(listOf<NavKey>(ReceiptsKey), state.backStacks.getValue(TopLevelDestination.Receipts).toList())
    }

    @Test
    fun backPopsCurrentTabThenReturnsToStartTab() {
        navigator.selectTab(TopLevelDestination.Settings)
        navigator.navigate(ProductDetailKey(1))

        assertTrue(navigator.goBack())
        assertEquals(SettingsKey, state.currentKey)

        assertTrue(navigator.goBack())
        assertEquals(TopLevelDestination.Products, state.topLevelDestination)
        assertEquals(ProductsKey, state.currentKey)
    }

    @Test
    fun backAtStartRootReportsNothingToPop() {
        assertFalse(navigator.goBack())
        assertEquals(ProductsKey, state.currentKey)
    }
}

class NavKeySerializationTest : PlatformTest() {

    @Test
    fun allKeysRoundTripThroughRegisteredSerializers() {
        val keys = listOf(ProductsKey, WarrantiesKey, ReceiptsKey, SettingsKey, ProductDetailKey(42))
        val serializer = NavBackStackSerializer(PolymorphicSerializer(NavKey::class))
        val saved = encodeToSavedState(serializer, NavBackStack(*keys.toTypedArray()), KeepProofSavedStateConfiguration)
        val restored = decodeFromSavedState(serializer, saved, KeepProofSavedStateConfiguration)
        assertEquals(keys, restored.toList())
    }
}
