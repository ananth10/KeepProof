package com.ananth.keepproof

import androidx.compose.ui.window.ComposeUIViewController
import com.ananth.keepproof.di.ensureKoinStarted
import platform.UIKit.UIViewController

fun MainViewController(): UIViewController {
    ensureKoinStarted()
    return ComposeUIViewController { App() }
}
