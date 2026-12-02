package com.example.core_domain.usecase.tasks

import com.example.core_domain.repository.TaskRepository
import javax.inject.Inject

class ToggleTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long) {
        validateTaskId(taskId)
        repository.toggleTask(taskId)
    }
}