package com.ananth.keepproof.lock

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import com.ananth.keepproof.designsystem.KeepProofPrimaryButton
import com.ananth.keepproof.designsystem.KeepProofTheme
import com.ananth.keepproof.feature.ScreenTags

/**
 * Shows [content] only while unlocked. While locked, [content] is not composed, so no receipt or
 * product data can be displayed.
 */
@Composable
fun LockGate(
    isLocked: Boolean,
    onUnlockRequest: () -> Unit,
    content: @Composable () -> Unit,
) {
    if (isLocked) LockScreen(onUnlockRequest) else content()
}

@Composable
private fun LockScreen(onUnlockRequest: () -> Unit) {
    val spacing = KeepProofTheme.spacing
    Surface(modifier = Modifier.fillMaxSize().testTag(ScreenTags.Lock)) {
        Column(
            modifier = Modifier.safeDrawingPadding().padding(spacing.xl),
            verticalArrangement = Arrangement.spacedBy(spacing.lg, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(Icons.Filled.Lock, contentDescription = null)
            Text(
                "KeepProof is locked",
                style = KeepProofTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
            )
            KeepProofPrimaryButton(text = "Unlock", onClick = onUnlockRequest)
        }
    }
}
