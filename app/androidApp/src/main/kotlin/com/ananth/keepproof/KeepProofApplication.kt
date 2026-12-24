package com.ananth.keepproof

import android.app.Application
import com.ananth.keepproof.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class KeepProofApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@KeepProofApplication)
        }
    }
}
