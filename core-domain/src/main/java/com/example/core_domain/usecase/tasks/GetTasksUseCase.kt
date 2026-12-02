package com.example.core_domain.usecase.tasks

import com.example.core_domain.repository.TaskRepository
import java.time.LocalDate
import javax.inject.Inject

class GetTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(date: String) =
        repository.getTasksForDate(
            LocalDate.parse(date).toString()
        )
}