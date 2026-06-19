package com.np.koshvio

import android.app.Application
import com.np.koshvio.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class HamroKarobarApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidLogger()
            androidContext(this@HamroKarobarApplication)
        }
    }
}
