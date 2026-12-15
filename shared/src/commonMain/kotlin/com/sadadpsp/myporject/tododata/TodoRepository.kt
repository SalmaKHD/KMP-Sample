package com.sadadpsp.myporject.tododata

import com.sadadpsp.myporject.tododomain.TodoModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepository(
    private val todoDao: TodoDao
) {
    suspend fun insert(todoModel: TodoModel) {
        return todoDao.insert(TodoEntity(
            title = todoModel.title,
            content = todoModel.content
        ))
    }

    suspend fun getAllTasksAsFlow(): Flow<List<TodoEntity>> {
        return todoDao.getAllAsFlow().map {
            it.map {
                TodoEntity(
                    title = it.title,
                    content = it.content
                )
            }
        }
    }
}