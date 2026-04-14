package com.example.prac5_4.presentation.viewmodel

import com.example.prac5_4.domain.model.TodoItem
import kotlinx.coroutines.flow.StateFlow

interface ITodoViewModel {
    val todos: StateFlow<List<TodoItem>>
    val isCompletedColorEnabled: StateFlow<Boolean>
    fun addTodo(todo: TodoItem)
    fun updateTodo(todo: TodoItem)
    fun deleteTodo(todo: TodoItem)
    fun toggleTodo(id: Int)
    fun setCompletedColorEnabled(enabled: Boolean)
}