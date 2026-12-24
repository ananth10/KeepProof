package com.ananth.keepproof.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.ananth.keepproof.feature.ProductDetailScreen
import com.ananth.keepproof.feature.ProductsScreen
import com.ananth.keepproof.feature.ReceiptsScreen
import com.ananth.keepproof.feature.SettingsScreen
import com.ananth.keepproof.feature.WarrantiesScreen

fun tabTag(destination: TopLevelDestination) = "tab-${destination.name.lowercase()}"

@Composable
fun KeepProofNavHost(navigator: Navigator, modifier: Modifier = Modifier) {
    val state = navigator.state
    val provider = entryProvider {
        entry<ProductsKey> { ProductsScreen() }
        entry<WarrantiesKey> { WarrantiesScreen() }
        entry<ReceiptsKey> { ReceiptsScreen() }
        entry<SettingsKey> { SettingsScreen() }
        entry<ProductDetailKey> { key ->
            ProductDetailScreen(productId = key.productId, onNavigateBack = { navigator.goBack() })
        }
    }

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                TopLevelDestination.entries.forEach { destination ->
                    NavigationBarItem(
                        selected = destination == state.topLevelDestination,
                        onClick = { navigator.selectTab(destination) },
                        icon = { Icon(destination.icon, contentDescription = null) },
                        label = { Text(destination.label) },
                        modifier = Modifier.testTag(tabTag(destination)),
                    )
                }
            }
        },
    ) { padding ->
        NavDisplay(
            entries = state.toDecoratedEntries(provider),
            onBack = { navigator.goBack() },
            modifier = Modifier.padding(padding).consumeWindowInsets(padding),
        )
    }
}
