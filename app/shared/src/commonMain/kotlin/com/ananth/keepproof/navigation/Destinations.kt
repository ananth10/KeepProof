package com.ananth.keepproof.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import androidx.savedstate.serialization.SavedStateConfiguration
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

@Serializable
data object ProductsKey : NavKey

@Serializable
data object WarrantiesKey : NavKey

@Serializable
data object ReceiptsKey : NavKey

@Serializable
data object SettingsKey : NavKey

@Serializable
data class ProductDetailKey(val productId: Long) : NavKey

enum class TopLevelDestination(
    val key: NavKey,
    val label: String,
    val icon: ImageVector,
) {
    Products(ProductsKey, "Products", Icons.Filled.ShoppingCart),
    Warranties(WarrantiesKey, "Warranties", Icons.Filled.DateRange),
    Receipts(ReceiptsKey, "Receipts", Icons.AutoMirrored.Filled.List),
    Settings(SettingsKey, "Settings", Icons.Filled.Settings),
    ;

    companion object {
        val Start = Products

        fun forKey(key: NavKey): TopLevelDestination? = entries.firstOrNull { it.key == key }
    }
}

/**
 * Saved-state configuration for KeepProof back stacks. Every [NavKey] type must be registered
 * here, because iOS cannot discover serializers by reflection.
 */
val KeepProofSavedStateConfiguration = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(ProductsKey::class)
            subclass(WarrantiesKey::class)
            subclass(ReceiptsKey::class)
            subclass(SettingsKey::class)
            subclass(ProductDetailKey::class)
        }
    }
}
