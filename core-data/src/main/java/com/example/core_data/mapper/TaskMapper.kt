package com.example.core_data.mapper

import com.example.core_data.local.entity.TaskEntity
import com.example.core_domain.model.Task
import com.example.core_domain.model.TaskPriority
import java.time.Instant
import java.time.LocalDateTime
import java.time.LocalTime

fun TaskEntity.toDomain(): Task {
    return Task(
        id = id,
        title = title,
        isCompleted = isCompleted,
        date = date,
        description = description,
        deadline = deadline?.let { LocalTime.parse(it) },
        startTime = startTime?.let { LocalTime.parse(it) },
        endTime = endTime?.let { LocalTime.parse(it) },
        priority = runCatching {
            TaskPriority.valueOf(priority)
        }.getOrDefault(TaskPriority.MEDIUM),
        categoryId = categoryId,
        reminderDateTime = reminderDateTime?.let {
            LocalDateTime.parse(it)
        },
        recurrenceRule = recurrenceRule,
        createdAt = Instant.parse(createdAt),
        updatedAt = Instant.parse(updatedAt)
    )
}

fun Task.toEntity(): TaskEntity {
    return TaskEntity(
        id = id,
        title = title,
        isCompleted = isCompleted,
        date = date,
        description = description,
        deadline = deadline?.toString(),
        startTime = startTime?.toString(),
        endTime = endTime?.toString(),
        priority = priority.name,
        categoryId = categoryId,
        reminderDateTime = reminderDateTime?.toString(),
        recurrenceRule = recurrenceRule,
        createdAt = createdAt.toString(),
        updatedAt = updatedAt.toString()
    )
}