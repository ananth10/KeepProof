package com.ananth.keepproof

import com.ananth.keepproof.di.appModule
import com.ananth.keepproof.di.platformModule
import com.ananth.keepproof.core.di.coreModule
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.dsl.module
import org.koin.test.verify.verify
import kotlin.test.Test

/** Static verification of every Koin definition's constructor dependencies (JVM only). */
@OptIn(KoinExperimentalAPI::class)
class KoinModuleVerificationTest {

    @Test
    fun allModulesVerify() {
        module { includes(coreModule, platformModule, appModule) }.verify()
    }
}
