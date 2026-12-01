package com.example.core_domain.usecase

import com.example.core_domain.repository.TaskRepository
import javax.inject.Inject

class GetTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(date: String) =
        repository.getTasksForDate(date)
}