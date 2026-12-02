package com.example.core_domain.model

import java.time.Instant
import java.time.LocalDateTime
import java.time.LocalTime

data class Task(
    val id: Long,
    val title: String,
    val isCompleted: Boolean,
    val date: String,
    val description: String = "",
    val deadline: LocalTime? = null,
    val startTime: LocalTime? = null,
    val endTime: LocalTime? = null,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val categoryId: Long? = null,
    val reminderDateTime: LocalDateTime? = null,
    val recurrenceRule: String? = null,
    val createdAt: Instant = Instant.now(),
    val updatedAt: Instant = Instant.now()
)