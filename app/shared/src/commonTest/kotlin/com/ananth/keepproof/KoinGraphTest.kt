package com.ananth.keepproof

import com.ananth.keepproof.di.keepProofModules
import com.ananth.keepproof.lock.RootViewModel
import org.koin.dsl.koinApplication
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.time.Clock

class KoinGraphTest {

    @Test
    fun keepProofGraphResolves() {
        val koin = koinApplication { modules(keepProofModules()) }.koin
        try {
            assertNotNull(koin.get<Clock>())
            assertNotNull(koin.get<Platform>())
            val viewModel = koin.get<RootViewModel>()
            assertFalse(viewModel.isLocked.value, "App lock is off by default")
        } finally {
            koin.close()
        }
    }
}
