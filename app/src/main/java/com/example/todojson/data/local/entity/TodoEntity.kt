package com.example.todojson.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey
    val id: Int = 0,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)