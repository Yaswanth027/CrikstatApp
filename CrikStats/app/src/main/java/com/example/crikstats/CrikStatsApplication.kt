package com.example.crikstats

import android.app.Application
import timber.log.Timber

class CrikStatsApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
        ServiceLocator.init()
    }
}
