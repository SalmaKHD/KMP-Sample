package com.sadadpsp.myporject.tododomain.usecase

import com.sadadpsp.myporject.tododata.TodoRepository
import com.sadadpsp.myporject.tododomain.model.TodoModel

class AddTaskUseCase(
    val todoRepository: TodoRepository
) {
    suspend operator fun invoke(todoModel: TodoModel) {
        todoRepository.insert(todoModel)
    }
}