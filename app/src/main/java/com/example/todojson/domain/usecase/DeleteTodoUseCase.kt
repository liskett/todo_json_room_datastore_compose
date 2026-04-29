package com.example.todojson.domain.usecase

import com.example.todojson.domain.repository.TodoRepository

class DeleteTodoUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(id: Int) = repository.deleteTodo(id)
}