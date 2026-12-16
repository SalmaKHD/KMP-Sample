package com.sadadpsp.myporject.tododata

import com.sadadpsp.myporject.tododomain.model.TodoModel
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

    fun getAllTasksAsFlow(): Flow<List<TodoModel>> {
        return todoDao.getAllAsFlow().map {
            it.map {
                TodoModel(
                    title = it.title,
                    content = it.content
                )
            }
        }
    }
}