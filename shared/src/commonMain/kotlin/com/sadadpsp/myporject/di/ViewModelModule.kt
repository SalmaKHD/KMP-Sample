package com.sadadpsp.myporject.di

import com.sadadpsp.myporject.AppDatabase
import com.sadadpsp.myporject.tododata.TodoDao
import com.sadadpsp.myporject.todopresentation.TodoViewModel
import org.koin.dsl.module

val viewModelModule = module {
    single<TodoViewModel> {
get()
    }
}