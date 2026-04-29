package com.example.todojson.presentation.factory

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todojson.data.TodoJsonDataSource
import com.example.todojson.data.local.TodoDatabase
import com.example.todojson.data.local.preferences.SettingsDataStore
import com.example.todojson.data.repository.TodoRepositoryImpl
import com.example.todojson.domain.usecase.*
import com.example.todojson.presentation.viewmodel.TodosViewModel

fun provideTodosViewModel(context: Context): ViewModelProvider.Factory {
    return object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            val database = TodoDatabase.getDatabase(context)
            val repository = TodoRepositoryImpl(database)
            val jsonDataSource = TodoJsonDataSource(context)
            val settingsDataStore = SettingsDataStore(context)

            val loadInitDataUseCase = LoadInitDataUseCase(repository, jsonDataSource)
            val getAllTodosUseCase = GetAllTodosUseCase(repository)
            val getTodoByIdUseCase = GetTodoByIdUseCase(repository)
            val addTodoUseCase = AddTodoUseCase(repository)
            val updateTodoUseCase = UpdateTodoUseCase(repository)
            val deleteTodoUseCase = DeleteTodoUseCase(repository)
            val toggleTodoUseCase = ToggleTodoUseCase(repository)
            val getMaxIdUseCase = GetMaxIdUseCase(repository)

            return TodosViewModel(
                loadInitDataUseCase = loadInitDataUseCase,
                getAllTodosUseCase = getAllTodosUseCase,
                getTodoByIdUseCase = getTodoByIdUseCase,
                addTodoUseCase = addTodoUseCase,
                updateTodoUseCase = updateTodoUseCase,
                deleteTodoUseCase = deleteTodoUseCase,
                toggleTodoUseCase = toggleTodoUseCase,
                settingsDataStore = settingsDataStore,
                getMaxIdUseCase = getMaxIdUseCase
            ) as T
        }
    }
}