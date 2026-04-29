package com.example.todojson.data.repository

import com.example.todojson.data.local.TodoDatabase
import com.example.todojson.data.mapper.toDomain
import com.example.todojson.data.mapper.toEntity
import com.example.todojson.domain.model.TodoItem
import com.example.todojson.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl(
    database: TodoDatabase
) : TodoRepository {

    private val todoDao = database.todoDao()

    override fun getAllTodos(): Flow<List<TodoItem>> {
        return todoDao.getAllTodos()
            .map { todo -> todo.map { it.toDomain() } }
    }

    override suspend fun getTodoById(id: Int): TodoItem? {
        return todoDao.getTodoById(id)?.toDomain()
    }

    override suspend fun addTodo(todo: TodoItem) {
        todoDao.insertTodo(todo.toEntity())
    }

    override suspend fun updateTodo(todo: TodoItem) {
        todoDao.updateTodo(todo.toEntity())
    }

    override suspend fun deleteTodo(id: Int) {
        todoDao.deleteTodo(id)
    }

    override suspend fun toggleTodo(id: Int) {
        val todo = todoDao.getTodoById(id)
        todo?.let {
            val updatedTodo = it.copy(isCompleted = !it.isCompleted)
            todoDao.updateTodo(updatedTodo)
        }
    }

    override suspend fun isDatabaseEmpty(): Boolean {
        return todoDao.getCount() == 0
    }
    override suspend fun getMaxId(): Int {
        return todoDao.getMaxId() ?: 0
    }
}