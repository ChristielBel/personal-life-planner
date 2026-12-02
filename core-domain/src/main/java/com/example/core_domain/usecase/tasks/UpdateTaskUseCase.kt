package com.example.core_domain.usecase.tasks

import com.example.core_domain.model.Task
import com.example.core_domain.repository.TaskRepository
import javax.inject.Inject

class UpdateTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task) {
        validateTaskId(task.id)
        validateTask(task)

        repository.updateTask(
            task.copy(title = task.title.trim())
        )
    }
}