package com.example.todojson.domain.usecase

import com.example.todojson.domain.model.TodoItem
import com.example.todojson.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class GetAllTodosUseCase(
    private val repository: TodoRepository
) {
    operator fun invoke(): Flow<List<TodoItem>> = repository.getAllTodos()
}