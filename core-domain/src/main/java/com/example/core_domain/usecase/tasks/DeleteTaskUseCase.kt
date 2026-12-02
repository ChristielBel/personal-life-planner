package com.example.core_domain.usecase.tasks

import com.example.core_domain.repository.TaskRepository
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long) {
        validateTaskId(taskId)
        repository.deleteTask(taskId)
    }
}