
package com.example.core_domain.repository

import com.example.core_domain.model.CalendarEvent
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

/**
 * Контракт для работы с событиями календаря.
 *
 * Реализация будет находиться в модуле core-data.
 */
interface CalendarRepository {

    /**
     * Наблюдает за событиями в указанном диапазоне дат.
     *
     * @param startDate начало диапазона включительно.
     * @param endDate конец диапазона не включительно.
     */
    fun observeEvents(
        startDate: LocalDate,
        endDate: LocalDate
    ): Flow<List<CalendarEvent>>

    /**
     * Получает событие по идентификатору.
     */
    suspend fun getEventById(id: Long): CalendarEvent?

    /**
     * Создаёт новое событие или обновляет существующее.
     *
     * @return идентификатор сохранённого события.
     */
    suspend fun saveEvent(event: CalendarEvent): Long

    /**
     * Удаляет событие.
     */
    suspend fun deleteEvent(id: Long)
}
