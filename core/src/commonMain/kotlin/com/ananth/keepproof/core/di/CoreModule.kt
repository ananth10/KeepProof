package com.ananth.keepproof.core.di

import kotlin.time.Clock
import org.koin.core.module.Module
import org.koin.dsl.module

/** Domain, data, and database bindings shared by all targets. */
val coreModule: Module = module {
    single<Clock> { Clock.System }
}
