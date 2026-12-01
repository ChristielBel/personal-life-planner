package com.example.core_domain.usecase.calendar

import com.example.core_domain.repository.CalendarRepository
import javax.inject.Inject

/**
 * Удаляет событие календаря по его идентификатору.
 */
class DeleteCalendarEventUseCase @Inject constructor(
    private val repository: CalendarRepository
) {
    suspend operator fun invoke(id: Long) {
        require(id > 0L) {
            "Идентификатор события должен быть положительным"
        }

        repository.deleteEvent(id)
    }
}
