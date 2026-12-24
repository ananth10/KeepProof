package com.ananth.keepproof

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ananth.keepproof.designsystem.KeepProofTheme
import com.ananth.keepproof.lock.LockGate
import com.ananth.keepproof.lock.RootViewModel
import com.ananth.keepproof.navigation.KeepProofNavHost
import com.ananth.keepproof.navigation.Navigator
import com.ananth.keepproof.navigation.rememberNavigationState
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun App() {
    val viewModel = koinViewModel<RootViewModel>()
    val isLocked by viewModel.isLocked.collectAsStateWithLifecycle()
    val navigationState = rememberNavigationState()
    val navigator = remember(navigationState) { Navigator(navigationState) }
    KeepProofApp(navigator = navigator, isLocked = isLocked, onUnlockRequest = viewModel::unlock)
}

@Composable
fun KeepProofApp(
    navigator: Navigator,
    isLocked: Boolean,
    onUnlockRequest: () -> Unit,
) {
    KeepProofTheme {
        LockGate(isLocked = isLocked, onUnlockRequest = onUnlockRequest) {
            KeepProofNavHost(navigator = navigator)
        }
    }
}
