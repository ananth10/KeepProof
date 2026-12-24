package com.ananth.keepproof.designsystem

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KeepProofTopAppBar(
    title: String,
    modifier: Modifier = Modifier,
    onNavigateBack: (() -> Unit)? = null,
    actions: @Composable () -> Unit = {},
) {
    CenterAlignedTopAppBar(
        title = { Text(title, style = KeepProofTheme.typography.titleLarge) },
        modifier = modifier,
        navigationIcon = {
            if (onNavigateBack != null) {
                IconButton(onClick = onNavigateBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
            }
        },
        actions = { actions() },
    )
}

@Composable
fun KeepProofListItem(
    headline: String,
    modifier: Modifier = Modifier,
    supporting: String? = null,
    trailing: String? = null,
    onClick: (() -> Unit)? = null,
) {
    ListItem(
        headlineContent = { Text(headline) },
        modifier = if (onClick != null) modifier.clickable(onClick = onClick) else modifier,
        supportingContent = supporting?.let { { Text(it) } },
        trailingContent = trailing?.let { { Text(it, style = KeepProofTheme.typography.labelLarge) } },
    )
}

@Composable
fun KeepProofEmptyState(
    title: String,
    message: String,
    modifier: Modifier = Modifier,
    action: (@Composable () -> Unit)? = null,
) {
    val spacing = KeepProofTheme.spacing
    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = spacing.xl),
        verticalArrangement = Arrangement.spacedBy(spacing.md, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(title, style = KeepProofTheme.typography.titleLarge, textAlign = TextAlign.Center)
        Text(
            message,
            style = KeepProofTheme.typography.bodyMedium,
            color = KeepProofTheme.colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        action?.invoke()
    }
}

@Composable
fun KeepProofPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    Button(
        onClick = onClick,
        modifier = modifier.heightIn(min = KeepProofTheme.spacing.minTouchTarget),
        enabled = enabled,
    ) { Text(text) }
}

@Composable
fun KeepProofSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.heightIn(min = KeepProofTheme.spacing.minTouchTarget),
        enabled = enabled,
    ) { Text(text) }
}

/**
 * Read-only field that shows a formatted date and reports taps so the caller can open a picker.
 */
@Composable
fun KeepProofDateField(
    label: String,
    value: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    isError: Boolean = false,
) {
    val interactionSource = remember { MutableInteractionSource() }
    LaunchedEffect(interactionSource) {
        interactionSource.interactions.collect { interaction ->
            if (interaction is PressInteraction.Release) onClick()
        }
    }
    OutlinedTextField(
        value = value,
        onValueChange = {},
        modifier = modifier.fillMaxWidth(),
        readOnly = true,
        label = { Text(label) },
        trailingIcon = { Icon(Icons.Filled.DateRange, contentDescription = null) },
        supportingText = supportingText?.let { { Text(it) } },
        isError = isError,
        singleLine = true,
        interactionSource = interactionSource,
    )
}

@Composable
fun KeepProofAmountField(
    label: String,
    amount: String,
    onAmountChange: (String) -> Unit,
    currencyCode: String,
    modifier: Modifier = Modifier,
    supportingText: String? = null,
    isError: Boolean = false,
) {
    OutlinedTextField(
        value = amount,
        onValueChange = { input -> sanitizeAmountInput(input)?.let(onAmountChange) },
        modifier = modifier.fillMaxWidth(),
        label = { Text(label) },
        prefix = { Text("$currencyCode ") },
        supportingText = supportingText?.let { { Text(it) } },
        isError = isError,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
    )
}

/**
 * Returns [input] normalized to digits with at most one `.` and two decimals, or `null` when the
 * input cannot be part of an amount and the edit should be rejected.
 */
fun sanitizeAmountInput(input: String): String? {
    val normalized = input.replace(',', '.')
    if (normalized.any { !it.isDigit() && it != '.' }) return null
    val parts = normalized.split('.')
    if (parts.size > 2) return null
    if (parts.size == 2 && parts[1].length > 2) return null
    return normalized
}
