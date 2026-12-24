package com.ananth.keepproof.core

import com.ananth.keepproof.core.di.coreModule
import org.koin.dsl.koinApplication
import kotlin.test.Test
import kotlin.test.assertSame
import kotlin.time.Clock

class CoreModuleTest {

    @Test
    fun providesSystemClock() {
        val koin = koinApplication { modules(coreModule) }.koin
        assertSame(Clock.System, koin.get<Clock>())
        koin.close()
    }
}
