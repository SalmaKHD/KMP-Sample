package com.sadadpsp.myporject.di

import com.sadadpsp.myporject.AppDatabase
import com.sadadpsp.myporject.tododata.TodoDao
import org.koin.dsl.module

val daoModule = module {
    single<TodoDao> {
        get<AppDatabase>().getTodoDao()
    }
}