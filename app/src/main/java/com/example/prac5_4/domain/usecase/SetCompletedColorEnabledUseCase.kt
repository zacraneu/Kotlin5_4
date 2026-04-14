package com.example.prac5_4.domain.usecase

import com.example.prac5_4.domain.repository.TodoRepository

class SetCompletedColorEnabledUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(enabled: Boolean) = repository.setCompletedColorEnabled(enabled)
}