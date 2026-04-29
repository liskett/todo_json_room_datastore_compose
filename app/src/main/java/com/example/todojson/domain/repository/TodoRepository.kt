package com.example.todojson.domain.repository

import com.example.todojson.domain.model.TodoItem
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun getAllTodos(): Flow<List<TodoItem>>
    suspend fun getTodoById(id: Int): TodoItem?
    suspend fun addTodo(todo: TodoItem)
    suspend fun updateTodo(todo: TodoItem)
    suspend fun deleteTodo(id: Int)
    suspend fun toggleTodo(id: Int)
    suspend fun isDatabaseEmpty(): Boolean
    suspend fun getMaxId(): Int
}