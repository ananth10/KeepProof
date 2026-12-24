package com.ananth.keepproof.feature

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.ananth.keepproof.designsystem.KeepProofEmptyState
import com.ananth.keepproof.designsystem.KeepProofTopAppBar

object ScreenTags {
    const val Products = "screen-products"
    const val Warranties = "screen-warranties"
    const val Receipts = "screen-receipts"
    const val Settings = "screen-settings"
    const val ProductDetail = "screen-product-detail"
    const val Lock = "screen-lock"
}

@Composable
private fun PlaceholderScreen(
    title: String,
    emptyTitle: String,
    emptyMessage: String,
    testTag: String,
    onNavigateBack: (() -> Unit)? = null,
) {
    Scaffold(
        modifier = Modifier.testTag(testTag),
        topBar = { KeepProofTopAppBar(title = title, onNavigateBack = onNavigateBack) },
    ) { padding ->
        KeepProofEmptyState(
            title = emptyTitle,
            message = emptyMessage,
            modifier = Modifier.padding(padding),
        )
    }
}

@Composable
fun ProductsScreen() = PlaceholderScreen(
    title = "Products",
    emptyTitle = "No products yet",
    emptyMessage = "Products you track will appear here.",
    testTag = ScreenTags.Products,
)

@Composable
fun WarrantiesScreen() = PlaceholderScreen(
    title = "Warranties",
    emptyTitle = "No warranties yet",
    emptyMessage = "Upcoming and expired warranties will appear here.",
    testTag = ScreenTags.Warranties,
)

@Composable
fun ReceiptsScreen() = PlaceholderScreen(
    title = "Receipts",
    emptyTitle = "No receipts yet",
    emptyMessage = "Receipts you capture or import will appear here.",
    testTag = ScreenTags.Receipts,
)

@Composable
fun SettingsScreen() = PlaceholderScreen(
    title = "Settings",
    emptyTitle = "Settings",
    emptyMessage = "App lock and other settings will appear here.",
    testTag = ScreenTags.Settings,
)

@Composable
fun ProductDetailScreen(productId: Long, onNavigateBack: () -> Unit) = PlaceholderScreen(
    title = "Product",
    emptyTitle = "Product #$productId",
    emptyMessage = "Product details will appear here.",
    testTag = ScreenTags.ProductDetail,
    onNavigateBack = onNavigateBack,
)
