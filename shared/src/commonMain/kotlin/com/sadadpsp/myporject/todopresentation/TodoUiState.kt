package com.sadadpsp.myporject.todopresentation

import com.sadadpsp.myporject.tododomain.model.TodoModel

data class TodoUiState(
    val todos: List<TodoModel> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)