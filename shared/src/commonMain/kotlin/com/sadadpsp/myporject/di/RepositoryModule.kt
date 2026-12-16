package com.sadadpsp.myporject.di

import com.sadadpsp.myporject.tododata.TodoRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<TodoRepository> {
        TodoRepository(
            todoDao = get()
        )
    }
}