package com.sadadpsp.myporject.spacetutorial

import org.koin.core.module.dsl.viewModel
import com.sadadpsp.myporject.spacetutorial.cache.AndroidDatabaseDriverFactory
import com.sadadpsp.myporject.spacetutorial.network.SpaceApi
import org.koin.dsl.module
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val appModule = module {
    single<SpaceApi> { SpaceApi() }
    single<SpaceSDK> {
        SpaceSDK(
            databaseDriverFactory = AndroidDatabaseDriverFactory(androidContext()),
            api = get()
        )
    }
    viewModel { RocketLaunchViewModel(sdk = get()) }
}

