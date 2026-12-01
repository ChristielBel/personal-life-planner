package com.example.core_domain.usecase.calendar

import com.example.core_domain.model.CalendarEvent
import com.example.core_domain.repository.CalendarRepository
import javax.inject.Inject

/**
 * Создаёт новое событие календаря или обновляет существующее.
 */
class SaveCalendarEventUseCase @Inject constructor(
    private val repository: CalendarRepository
) {
    suspend operator fun invoke(event: CalendarEvent): Long {
        require(event.title.isNotBlank()) {
            "Название события не может быть пустым"
        }

        require(event.endDateTime.isAfter(event.startDateTime)) {
            "Время окончания должно быть позже времени начала"
        }

        require(runCatching {
            java.time.ZoneId.of(event.timeZoneId)
        }.isSuccess) {
            "Некорректный часовой пояс"
        }

        return repository.saveEvent(event)
    }
}
