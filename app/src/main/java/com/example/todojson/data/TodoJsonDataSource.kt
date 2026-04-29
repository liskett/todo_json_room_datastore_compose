package com.example.todojson.data

import android.content.Context
import android.util.Log
import com.example.todojson.data.remote.TodoDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoJsonDataSource(private val context: Context) {
    private val gson = Gson()

    suspend fun loadTodosFromJson(): List<TodoDto> {
        return withContext(Dispatchers.IO) {
            val json = context.assets.open("todos.json").bufferedReader().use { it.readText() }
            val type = object : TypeToken<List<TodoDto>>() {}.type
            val result: List<TodoDto> = gson.fromJson(json, type)
            Log.d("rrr", "Загружено ${result.size} задач из JSON")
            result
        }
    }

}