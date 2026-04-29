package com.example.todojson.domain.usecase

import com.example.todojson.domain.model.TodoItem
import com.example.todojson.domain.repository.TodoRepository

class GetTodoByIdUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(id: Int): TodoItem? = repository.getTodoById(id)
}