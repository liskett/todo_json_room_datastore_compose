package com.example.todojson.domain.usecase

import com.example.todojson.domain.repository.TodoRepository

class ToggleTodoUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}