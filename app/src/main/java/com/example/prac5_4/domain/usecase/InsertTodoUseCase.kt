package com.example.prac5_4.domain.usecase

import com.example.prac5_4.domain.model.TodoItem
import com.example.prac5_4.domain.repository.TodoRepository

class InsertTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(todo: TodoItem) = repository.insertTodo(todo)
}