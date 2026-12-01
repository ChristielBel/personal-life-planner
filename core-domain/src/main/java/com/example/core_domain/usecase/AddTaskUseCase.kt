package com.example.core_domain.usecase

import com.example.core_domain.model.Task
import com.example.core_domain.repository.TaskRepository
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(title: String, date: String) {
        val task = Task(
            id = 0L,
            title = title.trim(),
            isCompleted = false,
            date = date
        )
        repository.addTask(task)
    }
}
