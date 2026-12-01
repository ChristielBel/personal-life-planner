package com.example.core_data.mapper

import com.example.core_data.local.entity.CalendarEventEntity
import com.example.core_domain.model.CalendarEvent
import java.time.Instant
import java.time.LocalDateTime

/**
 * Преобразования между доменной моделью и Room Entity.
 */

fun CalendarEventEntity.toDomain(): CalendarEvent {
    return CalendarEvent(
        id = id,
        title = title,
        description = description,
        startDateTime = LocalDateTime.parse(startDateTime),
        endDateTime = LocalDateTime.parse(endDateTime),
        isAllDay = isAllDay,
        timeZoneId = timeZoneId,
        location = location,
        colorArgb = colorArgb,
        categoryId = categoryId,
        recurrenceRule = recurrenceRule,
        createdAt = Instant.parse(createdAt),
        updatedAt = Instant.parse(updatedAt)
    )
}

fun CalendarEvent.toEntity(): CalendarEventEntity {
    return CalendarEventEntity(
        id = id,
        title = title,
        description = description,
        startDateTime = startDateTime.toString(),
        endDateTime = endDateTime.toString(),
        isAllDay = isAllDay,
        timeZoneId = timeZoneId,
        location = location,
        colorArgb = colorArgb,
        categoryId = categoryId,
        recurrenceRule = recurrenceRule,
        createdAt = createdAt.toString(),
        updatedAt = updatedAt.toString()
    )
}