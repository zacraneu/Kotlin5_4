package com.example.prac5_4.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prac5_4.domain.model.TodoItem
import com.example.prac5_4.domain.usecase.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val insertTodoUseCase: InsertTodoUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val loadInitialTodosUseCase: LoadInitialTodosUseCase,
    private val getCompletedColorEnabledUseCase: GetCompletedColorEnabledUseCase,
    private val setCompletedColorEnabledUseCase: SetCompletedColorEnabledUseCase
) : ViewModel(), ITodoViewModel {

    private val _todos = MutableStateFlow<List<TodoItem>>(emptyList())
    override val todos: StateFlow<List<TodoItem>> = _todos

    private val _isCompletedColorEnabled = MutableStateFlow(false)
    override val isCompletedColorEnabled: StateFlow<Boolean> = _isCompletedColorEnabled

    init {
        loadInitialData()
        observeTodos()
        observeColorSetting()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            loadInitialTodosUseCase()
        }
    }

    private fun observeTodos() {
        viewModelScope.launch {
            getTodosUseCase().collect { todoList ->
                _todos.value = todoList
            }
        }
    }

    private fun observeColorSetting() {
        viewModelScope.launch {
            getCompletedColorEnabledUseCase().collect { enabled ->
                _isCompletedColorEnabled.value = enabled
            }
        }
    }

    override fun addTodo(todo: TodoItem) {
        viewModelScope.launch {
            insertTodoUseCase(todo)
        }
    }

    override fun updateTodo(todo: TodoItem) {
        viewModelScope.launch {
            updateTodoUseCase(todo)
        }
    }

    override fun deleteTodo(todo: TodoItem) {
        viewModelScope.launch {
            deleteTodoUseCase(todo)
        }
    }

    override fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
        }
    }

    override fun setCompletedColorEnabled(enabled: Boolean) {
        viewModelScope.launch {
            setCompletedColorEnabledUseCase(enabled)
        }
    }
}