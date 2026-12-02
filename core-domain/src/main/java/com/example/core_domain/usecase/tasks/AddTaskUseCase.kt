package com.example.core_domain.usecase.tasks

import com.example.core_domain.model.Task
import com.example.core_domain.model.TaskPriority
import com.example.core_domain.repository.TaskRepository
import java.time.LocalDateTime
import java.time.LocalTime
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(
        title: String,
        date: String,
        description: String = "",
        deadline: LocalTime? = null,
        startTime: LocalTime? = null,
        endTime: LocalTime? = null,
        priority: TaskPriority = TaskPriority.MEDIUM,
        categoryId: Long? = null,
        reminderDateTime: LocalDateTime? = null,
        recurrenceRule: String? = null
    ) {
        val task = Task(
            id = 0L,
            title = title.trim(),
            isCompleted = false,
            date = date,
            description = description.trim(),
            deadline = deadline,
            startTime = startTime,
            endTime = endTime,
            priority = priority,
            categoryId = categoryId,
            reminderDateTime = reminderDateTime,
            recurrenceRule = recurrenceRule
        )

        validateTask(task)
        repository.addTask(task)
    }
}