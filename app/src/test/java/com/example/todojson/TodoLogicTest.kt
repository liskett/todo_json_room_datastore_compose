package com.example.todojson

import com.example.todojson.domain.model.TodoItem
import com.example.todojson.domain.repository.TodoRepository
import com.example.todojson.domain.usecase.GetAllTodosUseCase
import com.example.todojson.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test


class TestRepository : TodoRepository {
    private var todos = mutableListOf(
        TodoItem(1, "Task 1", "Desc1", false),
        TodoItem(2, "Task 2", "Desc2", false),
        TodoItem(3, "Task 3", "Desc3", false)
    )
    override suspend fun getTodos() = todos
    override suspend fun toggleTodo(id: Int) {
        val index = todos.indexOfFirst { it.id == id }
        if (index != -1) {
            todos[index] = todos[index].copy(isCompleted = !todos[index].isCompleted)
        }
    }
}

class TodoLogicTest {

    @Test
    fun `getTodos should return 3 items`() = runBlocking {
        val repository = TestRepository()
        val useCase = GetAllTodosUseCase(repository)

        val result = useCase()
        assertEquals("Task 1", result[0].title)
        assertEquals("Task 2", result[1].title)
        assertEquals("Task 3", result[2].title)
        assertEquals(3, result.size)
    }

    @Test
    fun `toggleTodo should change isCompleted status`() = runBlocking {
        val repository = TestRepository()
        val toggleUseCase = ToggleTodoUseCase(repository)

        toggleUseCase(1)

        val updatedTask = repository.getTodos().first { it.id == 1 }

        assertEquals(true, updatedTask.isCompleted)
    }
}