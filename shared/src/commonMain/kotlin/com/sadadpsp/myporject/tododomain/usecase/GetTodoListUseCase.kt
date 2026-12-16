package com.sadadpsp.myporject.tododomain.usecase

import com.sadadpsp.myporject.tododata.TodoRepository
import com.sadadpsp.myporject.tododomain.model.TodoModel
import kotlinx.coroutines.flow.Flow

class GetTodoListUseCase(
    val todoRepository: TodoRepository
) {
    operator fun invoke(): Flow<List<TodoModel>> =
        todoRepository.getAllTasksAsFlow()
}