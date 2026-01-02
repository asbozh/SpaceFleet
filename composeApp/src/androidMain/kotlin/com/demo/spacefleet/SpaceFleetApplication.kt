package com.demo.spacefleet

import android.app.Application
import com.demo.spacefleet.di.initKoin
import org.koin.android.ext.koin.androidContext

class SpaceFleetApplication: Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@SpaceFleetApplication)
        }

    }
}