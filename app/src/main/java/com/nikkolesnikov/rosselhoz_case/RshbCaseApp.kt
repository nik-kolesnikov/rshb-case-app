package com.nikkolesnikov.rosselhoz_case

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class RshbCaseApp: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@RshbCaseApp)
            modules(rshbCaseModule)
        }
    }
}