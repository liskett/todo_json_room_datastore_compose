package com.example.todojson.data.mapper

import com.example.todojson.data.local.entity.TodoEntity
import com.example.todojson.data.remote.TodoDto
import com.example.todojson.domain.model.TodoItem

fun TodoDto.toDomain() = TodoItem(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted
)

fun TodoEntity.toDomain() = TodoItem(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted
)

fun TodoItem.toEntity() = TodoEntity(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted
)