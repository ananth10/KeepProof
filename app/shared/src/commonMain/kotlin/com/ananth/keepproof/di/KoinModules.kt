package com.ananth.keepproof.di

import com.ananth.keepproof.core.di.coreModule
import com.ananth.keepproof.lock.RootViewModel
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val appModule: Module = module {
    viewModelOf(::RootViewModel)
}

/** Platform services (camera, OCR, notifications, biometrics, file storage) for each target. */
expect val platformModule: Module

fun keepProofModules(): List<Module> = listOf(coreModule, platformModule, appModule)

fun initKoin(config: KoinAppDeclaration = {}): KoinApplication = startKoin {
    config()
    modules(keepProofModules())
}
