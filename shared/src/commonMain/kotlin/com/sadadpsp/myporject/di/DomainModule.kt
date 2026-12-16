package com.sadadpsp.myporject.di

import com.sadadpsp.myporject.tododomain.usecase.AddTaskUseCase
import com.sadadpsp.myporject.tododomain.usecase.GetTodoListUseCase
import org.koin.dsl.module

val domainModule = module {
    factory {
        GetTodoListUseCase(
            todoRepository = get()
        )
    }

    factory {
        AddTaskUseCase(
            todoRepository = get()
        )
    }
}