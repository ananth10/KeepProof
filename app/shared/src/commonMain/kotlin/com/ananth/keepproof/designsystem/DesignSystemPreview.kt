package com.ananth.keepproof.designsystem

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview

/** Renders every shared component; used by previews and theme UI tests. */
@Composable
fun DesignSystemCatalog(darkTheme: Boolean) {
    KeepProofTheme(darkTheme = darkTheme) {
        Surface(modifier = Modifier.testTag(DesignSystemCatalogTag)) {
            val spacing = KeepProofTheme.spacing
            Column(verticalArrangement = Arrangement.spacedBy(spacing.sm)) {
                KeepProofTopAppBar(title = "KeepProof", onNavigateBack = {})
                KeepProofListItem(
                    headline = "Noise-cancelling headphones",
                    supporting = "Warranty until 12 Mar 2028",
                    trailing = "INR 24,990",
                    onClick = {},
                )
                Column(
                    modifier = Modifier.padding(horizontal = spacing.screenHorizontal),
                    verticalArrangement = Arrangement.spacedBy(spacing.sm),
                ) {
                    KeepProofDateField(label = "Purchase date", value = "12 Mar 2026", onClick = {})
                    KeepProofAmountField(
                        label = "Total",
                        amount = "24990.00",
                        onAmountChange = {},
                        currencyCode = "INR",
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(spacing.sm)) {
                        KeepProofPrimaryButton(text = "Save", onClick = {})
                        KeepProofSecondaryButton(text = "Cancel", onClick = {})
                    }
                }
                KeepProofEmptyState(
                    title = "No products yet",
                    message = "Add a product to track its warranty.",
                )
            }
        }
    }
}

internal const val DesignSystemCatalogTag = "design-system-catalog"

@Preview
@Composable
private fun DesignSystemLightPreview() = DesignSystemCatalog(darkTheme = false)

@Preview
@Composable
private fun DesignSystemDarkPreview() = DesignSystemCatalog(darkTheme = true)
