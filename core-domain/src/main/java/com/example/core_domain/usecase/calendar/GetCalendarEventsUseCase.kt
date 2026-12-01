package com.example.core_domain.usecase.calendar

import com.example.core_domain.model.CalendarEvent
import com.example.core_domain.repository.CalendarRepository
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
import javax.inject.Inject

/**
 * Получает поток событий календаря за выбранный период.
 */
class GetCalendarEventsUseCase @Inject constructor(
    private val repository: CalendarRepository
) {
    operator fun invoke(
        startDate: LocalDate,
        endDate: LocalDate
    ): Flow<List<CalendarEvent>> {
        require(endDate.isAfter(startDate)) {
            "Дата окончания должна быть позже даты начала"
        }

        return repository.observeEvents(startDate, endDate)
    }
}
