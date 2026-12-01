package com.example.feature_calendar

import java.time.LocalDate

/**
 * Действия пользователя на экране календаря.
 */
sealed interface CalendarUiEvent {

    data class SelectDate(
        val date: LocalDate
    ) : CalendarUiEvent

    data class ChangeViewMode(
        val mode: CalendarViewMode
    ) : CalendarUiEvent

    data object PreviousPeriod : CalendarUiEvent
    data object NextPeriod : CalendarUiEvent
    data object GoToToday : CalendarUiEvent

    data object OpenCreateDialog : CalendarUiEvent

    data class OpenEditDialog(
        val eventId: Long
    ) : CalendarUiEvent

    data object CloseEventDialog : CalendarUiEvent

    data class UpdateEventTitle(val value: String) : CalendarUiEvent
    data class UpdateEventDescription(val value: String) : CalendarUiEvent
    data class UpdateEventDate(val value: String) : CalendarUiEvent
    data class UpdateEventStartTime(val value: String) : CalendarUiEvent
    data class UpdateEventEndTime(val value: String) : CalendarUiEvent
    data class UpdateEventIsAllDay(val value: Boolean) : CalendarUiEvent
    data class UpdateEventLocation(val value: String) : CalendarUiEvent

    data object SaveEvent : CalendarUiEvent

    data class RequestDeleteEvent(val id: Long) : CalendarUiEvent
    data object ConfirmDeleteEvent : CalendarUiEvent
    data object CancelDeleteEvent : CalendarUiEvent
}
