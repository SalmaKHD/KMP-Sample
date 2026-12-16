package com.sadadpsp.myporject

import android.app.Application
import com.sadadpsp.myporject.di.daoModule
import com.sadadpsp.myporject.di.domainModule
import com.sadadpsp.myporject.di.platformDatabaseModule
import com.sadadpsp.myporject.di.repositoryModule
import com.sadadpsp.myporject.di.viewModelModule
import com.sadadpsp.myporject.spacetutorial.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MainApplication)
            modules(
                appModule,
                platformDatabaseModule,
                daoModule,
                viewModelModule,
                repositoryModule,
                domainModule
            )
        }
    }
}