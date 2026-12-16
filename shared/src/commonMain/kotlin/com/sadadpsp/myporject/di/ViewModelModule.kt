package com.sadadpsp.myporject.di

import org.koin.core.module.dsl.viewModel
import com.sadadpsp.myporject.todopresentation.TodoViewModel
import org.koin.dsl.module

val viewModelModule = module {
    viewModel {
        TodoViewModel(get(), get())
    }
}