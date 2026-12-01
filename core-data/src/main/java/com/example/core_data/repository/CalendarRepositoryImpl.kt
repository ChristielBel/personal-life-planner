package com.example.core_data.repository

import com.example.core_data.local.dao.CalendarEventDao
import com.example.core_data.mapper.toDomain
import com.example.core_data.mapper.toEntity
import com.example.core_domain.model.CalendarEvent
import com.example.core_domain.repository.CalendarRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import javax.inject.Inject

/**
 * Реализация CalendarRepository на основе Room.
 */
class CalendarRepositoryImpl @Inject constructor(
    private val calendarEventDao: CalendarEventDao
) : CalendarRepository {

    override fun observeEvents(
        startDate: LocalDate,
        endDate: LocalDate
    ): Flow<List<CalendarEvent>> {
        return calendarEventDao.observeEvents(
            startDateTime = startDate.atStartOfDay().toString(),
            endDateTime = endDate.atStartOfDay().toString()
        ).map { events ->
            events.map { it.toDomain() }
        }
    }

    override suspend fun getEventById(id: Long): CalendarEvent? {
        return calendarEventDao.getEventById(id)?.toDomain()
    }

    override suspend fun saveEvent(event: CalendarEvent): Long {
        return calendarEventDao.insertEvent(event.toEntity())
    }

    override suspend fun deleteEvent(id: Long) {
        calendarEventDao.deleteEvent(id)
    }
}