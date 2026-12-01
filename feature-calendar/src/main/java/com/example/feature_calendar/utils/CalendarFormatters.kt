package com.example.feature_calendar.utils

import android.text.format.DateFormat as AndroidDateFormat
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle
import java.util.Locale

internal fun formatCalendarDate(
    date: LocalDate,
    locale: Locale
): String {
    return date.format(
        DateTimeFormatter
            .ofLocalizedDate(FormatStyle.LONG)
            .withLocale(locale)
    )
}

internal fun formatCalendarTime(
    dateTime: LocalDateTime,
    locale: Locale,
    is24Hour: Boolean
): String {
    val skeleton = if (is24Hour) "Hm" else "hm"

    val pattern = AndroidDateFormat.getBestDateTimePattern(
        locale,
        skeleton
    )

    return dateTime.format(
        DateTimeFormatter.ofPattern(pattern, locale)
    )
}

/**
 * Форматирует подпись часа на временной шкале.
 *
 * 24 часа: 00:00, 01:00, 13:00
 * 12 часов: 12 AM, 1 AM, 1 PM
 */
internal fun formatCalendarHour(
    hour: Int,
    locale: Locale,
    is24Hour: Boolean
): String {
    val time = LocalTime.of(hour, 0)
    val skeleton = if (is24Hour) "Hm" else "ha"

    val pattern = AndroidDateFormat.getBestDateTimePattern(
        locale,
        skeleton
    )

    return time.format(
        DateTimeFormatter.ofPattern(pattern, locale)
    )
}

internal fun formatCalendarTimeRange(
    startDateTime: LocalDateTime,
    endDateTime: LocalDateTime,
    locale: Locale,
    is24Hour: Boolean
): String {
    return "${formatCalendarTime(startDateTime, locale, is24Hour)} – " +
            formatCalendarTime(endDateTime, locale, is24Hour)
}

internal fun formatCalendarDateTime(
    dateTime: LocalDateTime,
    locale: Locale,
    is24Hour: Boolean
): String {
    val date = dateTime.toLocalDate().format(
        DateTimeFormatter
            .ofLocalizedDate(FormatStyle.MEDIUM)
            .withLocale(locale)
    )

    val time = formatCalendarTime(
        dateTime = dateTime,
        locale = locale,
        is24Hour = is24Hour
    )

    return "$date, $time"
}
