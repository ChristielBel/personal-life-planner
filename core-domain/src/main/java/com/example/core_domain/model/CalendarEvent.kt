
package com.example.core_domain.model

import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

/**
 * Основная доменная модель события календаря.
 *
 * Хранит информацию о событии независимо от способа
 * отображения и хранения данных.
 */
data class CalendarEvent(
    val id: Long = 0L,

    val title: String,

    val description: String = "",

    val startDateTime: LocalDateTime,

    val endDateTime: LocalDateTime,

    val isAllDay: Boolean = false,

    val timeZoneId: String = ZoneId.systemDefault().id,

    val location: String? = null,

    val colorArgb: Long? = null,

    val categoryId: Long? = null,

    /**
     * Правило повторения события в формате RFC 5545 RRULE.
     * Например: FREQ=WEEKLY;BYDAY=MO,WE,FR
     */
    val recurrenceRule: String? = null,

    val createdAt: Instant = Instant.now(),

    val updatedAt: Instant = Instant.now()
)
