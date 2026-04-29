package com.example.todojson.domain.usecase

import android.util.Log
import com.example.todojson.data.TodoJsonDataSource
import com.example.todojson.data.mapper.toDomain
import com.example.todojson.domain.repository.TodoRepository

class LoadInitDataUseCase(
    private val repository: TodoRepository,
    private val jsonDataSource: TodoJsonDataSource
) {
    suspend operator fun invoke() {
        if (!repository.isDatabaseEmpty()) {
            Log.d("TodoApp", "База данных уже содержит задачи, пропускаем импорт")
            return
        }

        try {
            val todoDtos = jsonDataSource.loadTodosFromJson()
            val todos = todoDtos.map { it.toDomain() }

            todos.forEach { todo ->
                repository.addTodo(todo)
            }

            Log.d("TodoApp", "Успешно загружено ${todos.size} задач из JSON")
        } catch (e: Exception) {
            Log.e("TodoApp", "Ошибка загрузки начальных данных", e)
        }
    }
}