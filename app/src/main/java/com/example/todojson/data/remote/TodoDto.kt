package com.example.todojson.data.remote

data class TodoDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)