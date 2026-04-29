package com.example.todojson.domain.usecase

import com.example.todojson.domain.model.TodoItem
import com.example.todojson.domain.repository.TodoRepository

class UpdateTodoUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(todo: TodoItem) = repository.updateTodo(todo)
}