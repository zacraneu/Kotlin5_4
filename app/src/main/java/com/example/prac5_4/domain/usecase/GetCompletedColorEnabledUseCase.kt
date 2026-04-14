package com.example.prac5_4.domain.usecase

import com.example.prac5_4.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class GetCompletedColorEnabledUseCase(private val repository: TodoRepository) {
    operator fun invoke(): Flow<Boolean> = repository.isCompletedColorEnabled()
}