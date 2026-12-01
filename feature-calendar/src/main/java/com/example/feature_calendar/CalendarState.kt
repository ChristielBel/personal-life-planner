package com.example.feature_calendar

import com.example.core_domain.model.CalendarEvent
import java.time.LocalDate

data class CalendarState(
    val selectedDate: LocalDate = LocalDate.now(),
    val viewMode: CalendarViewMode = CalendarViewMode.MONTH,
    val events: List<CalendarEvent> = emptyList(),
    val isLoading: Boolean = false,
    val isEventDialogVisible: Boolean = false,
    val editingEventId: Long? = null,
    val eventTitle: String = "",
    val eventDescription: String = "",
    val eventDate: String = LocalDate.now().toString(),
    val eventStartTime: String = "09:00",
    val eventEndTime: String = "10:00",
    val eventIsAllDay: Boolean = false,
    val eventLocation: String = "",
    val errorMessage: String? = null,
    val eventToDelete: CalendarEvent? = null
)
