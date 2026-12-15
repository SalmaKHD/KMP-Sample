package com.sadadpsp.myporject.di

import com.sadadpsp.myporject.AppDatabase
import com.sadadpsp.myporject.todo.TodoDao
import org.koin.dsl.module

val databaseModule = module {
    single<TodoDao> {
        get<AppDatabase>().getTodoDao()
    }
}