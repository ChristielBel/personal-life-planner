package com.example.core_domain.usecase.tasks

import com.example.core_domain.repository.TaskRepository
import java.time.LocalDate
import javax.inject.Inject

class SeedInitialTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(date: String) {
        val normalizedDate = LocalDate.parse(date).toString()
        repository.seedInitialTasksIfEmpty(normalizedDate)
    }
}