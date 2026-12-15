package com.sadadpsp.myporject.di

import com.sadadpsp.myporject.AppDatabase
import com.sadadpsp.myporject.getDatabaseBuilder
import com.sadadpsp.myporject.getRoomDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val platformDatabaseModule = module {
    single<AppDatabase> {
        getRoomDatabase(builder = getDatabaseBuilder(androidContext()))
    }
}