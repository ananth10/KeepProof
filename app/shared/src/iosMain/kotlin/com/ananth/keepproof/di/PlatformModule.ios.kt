package com.ananth.keepproof.di

import com.ananth.keepproof.IOSPlatform
import com.ananth.keepproof.Platform
import org.koin.core.module.Module
import org.koin.dsl.module
import org.koin.mp.KoinPlatform

actual val platformModule: Module = module {
    single<Platform> { IOSPlatform() }
}

/** Starts Koin once; safe to call each time iOS creates the root view controller. */
fun ensureKoinStarted() {
    if (KoinPlatform.getKoinOrNull() == null) initKoin()
}
