package com.sadadpsp.myporject.spacetutorial

import com.sadadpsp.myporject.rocket.RocketLaunchViewModel
import org.koin.core.module.dsl.viewModel
import com.sadadpsp.myporject.spacetutorial.cache.AndroidDatabaseDriverFactory
import com.sadadpsp.myporject.spacetutorial.network.SpaceApi
import org.koin.dsl.module
import org.koin.android.ext.koin.androidContext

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

