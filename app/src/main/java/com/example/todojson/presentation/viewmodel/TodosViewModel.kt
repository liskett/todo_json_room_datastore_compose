package com.example.todojson.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todojson.data.local.preferences.SettingsDataStore
import com.example.todojson.domain.model.TodoItem
import com.example.todojson.domain.usecase.*
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodosViewModel(
    private val loadInitDataUseCase: LoadInitDataUseCase,
    getAllTodosUseCase: GetAllTodosUseCase,
    private val getTodoByIdUseCase: GetTodoByIdUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val updateTodoUseCase: UpdateTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val settingsDataStore: SettingsDataStore,
    private val getMaxIdUseCase: GetMaxIdUseCase
) : ViewModel() {

    val todos: StateFlow<List<TodoItem>> = getAllTodosUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )


    val completedColorEnabled: StateFlow<Boolean> = settingsDataStore.isCompletedColorEnabled
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = true
        )

    init {
        viewModelScope.launch {
            loadInitDataUseCase()
        }
    }

    fun addTodo(title: String, description: String) {
        viewModelScope.launch {
            val newTodo = TodoItem(
                id = getMaxId()+1,
                title = title,
                description = description,
                isCompleted = false
            )
            addTodoUseCase(newTodo)
        }
    }

    fun updateTodo(todo: TodoItem) {
        viewModelScope.launch {
            updateTodoUseCase(todo)
        }
    }

    fun deleteTodo(id: Int) {
        viewModelScope.launch {
            deleteTodoUseCase(id)
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            toggleTodoUseCase(id)
        }
    }

    suspend fun getTodoById(id: Int): TodoItem? {
        return getTodoByIdUseCase(id)
    }

    fun toggleCompletedColor() {
        viewModelScope.launch {
            settingsDataStore.setCompletedColorEnabled(!completedColorEnabled.value)
        }
    }
    suspend fun getMaxId(): Int{
        return getMaxIdUseCase()
    }
}