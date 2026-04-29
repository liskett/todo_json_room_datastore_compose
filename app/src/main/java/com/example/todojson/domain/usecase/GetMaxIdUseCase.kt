package com.example.todojson.domain.usecase

import com.example.todojson.domain.repository.TodoRepository

class GetMaxIdUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(): Int = repository.getMaxId()
}