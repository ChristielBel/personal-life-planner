package com.example.core_data.mapper

import com.example.core_data.local.entity.TaskEntity
import com.example.core_domain.model.Task

fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        title = title,
        isCompleted = isCompleted,
        date = date
    )
}

fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        isCompleted = isCompleted,
        date = date
    )
}