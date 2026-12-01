package com.example.core_data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Представляет событие календаря в локальной базе Room.
 *
 * Дата и время хранятся в ISO-формате.
 */
@Entity(tableName = "calendar_events")
data class CalendarEventEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    val title: String,

    val description: String,

    val startDateTime: String,

    val endDateTime: String,

    val isAllDay: Boolean,

    val timeZoneId: String,

    val location: String?,

    val colorArgb: Long?,

    val categoryId: Long?,

    val recurrenceRule: String?,

    val createdAt: String,

    val updatedAt: String
)