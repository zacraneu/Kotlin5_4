package com.example.prac5_4.domain.usecase

import com.example.prac5_4.domain.model.TodoItem
import com.example.prac5_4.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class GetTodosUseCase(private val repository: TodoRepository) {
    operator fun invoke(): Flow<List<TodoItem>> = repository.getTodos()
}