package com.example.todojson.domain.usecase

import com.example.todojson.domain.model.TodoItem
import com.example.todojson.domain.repository.TodoRepository

class AddTodoUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(todo: TodoItem) = repository.addTodo(todo)
}