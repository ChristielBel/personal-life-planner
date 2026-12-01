package com.example.core_domain.usecase

import com.example.core_domain.repository.TaskRepository
import javax.inject.Inject

class SeedInitialTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(date: String) {
        repository.seedInitialTasksIfEmpty(date)
    }
}
