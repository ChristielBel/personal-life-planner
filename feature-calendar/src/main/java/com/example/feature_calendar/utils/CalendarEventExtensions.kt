package com.example.feature_calendar.utils

import com.example.core_domain.model.CalendarEvent
import java.time.LocalDate

internal fun CalendarEvent.occursOn(date: LocalDate): Boolean {
    val dayStart = date.atStartOfDay()
    val nextDayStart = date.plusDays(1).atStartOfDay()

    return startDateTime.isBefore(nextDayStart) &&
            endDateTime.isAfter(dayStart)
}
