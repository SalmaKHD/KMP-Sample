package com.sadadpsp.myporject.spacetutorial

import com.sadadpsp.myporject.spacetutorial.cache.Database
import com.sadadpsp.myporject.spacetutorial.cache.DatabaseDriverFactory
import com.sadadpsp.myporject.spacetutorial.entity.RocketLaunch
import com.sadadpsp.myporject.spacetutorial.network.SpaceApi

class SpaceSDK(databaseDriverFactory: DatabaseDriverFactory, val api: SpaceApi) {
    private val database = Database(databaseDriverFactory)

    @Throws(Exception::class)
    suspend fun getLaunches(forceReload: Boolean): List<RocketLaunch> {
        val cachedLaunches = database.getAllLaunches()
        return if (cachedLaunches.isNotEmpty() && !forceReload) {
            cachedLaunches
        } else {
            api.getAllLaunches().also {
                database.clearAndCreateLaunches(it)
            }
        }
    }
}