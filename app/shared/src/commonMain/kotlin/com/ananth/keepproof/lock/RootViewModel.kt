package com.ananth.keepproof.lock

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Holds app-level lock state. App lock is off by default, so the app starts unlocked; the real
 * lock setting and authentication are added with the app-lock capability.
 */
class RootViewModel : ViewModel() {
    private val _isLocked = MutableStateFlow(false)
    val isLocked: StateFlow<Boolean> = _isLocked.asStateFlow()

    fun unlock() {
        _isLocked.value = false
    }
}
