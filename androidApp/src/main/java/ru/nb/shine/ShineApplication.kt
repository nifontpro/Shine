package ru.nb.shine

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import ru.nb.shine.di.initKoin

class ShineApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@ShineApplication)
            androidLogger()
        }
    }
}