package com.ananth.keepproof.di

import com.ananth.keepproof.AndroidPlatform
import com.ananth.keepproof.Platform
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module = module {
    single<Platform> { AndroidPlatform() }
}
