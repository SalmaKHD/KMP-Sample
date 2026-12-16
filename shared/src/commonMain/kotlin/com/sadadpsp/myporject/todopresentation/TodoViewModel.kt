package com.sadadpsp.myporject.todopresentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sadadpsp.myporject.tododata.TodoRepository
import com.sadadpsp.myporject.tododomain.TodoModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodoViewModel(
    val todoRepository: TodoRepository
): ViewModel() {
    private val _todoUiState: MutableStateFlow<TodoUiState> = MutableStateFlow(TodoUiState())
    val todoUiState = _todoUiState.asStateFlow()

    init {
        observeTodos()
    }

    private fun observeTodos() {
        viewModelScope.launch {
            todoRepository.getAllTasksAsFlow()
                .catch {
                    _todoUiState.update {
                        it.copy(
                            isLoading = false,
                            error = it.error
                        )
                    }
                }
                .collectLatest { list ->
                    _todoUiState.update {
                        it.copy(
                            todos = list,
                            isLoading = false,
                            error = null
                        )
                    }
                }
        }
    }

    fun insertTodo(title: String, content: String) {
        viewModelScope.launch {
            todoRepository.insert(
                TodoModel(
                    title = title,
                    content = content
                )
            )
        }
    }
}