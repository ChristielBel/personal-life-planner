package com.example.feature_calendar.utils

import com.example.core_domain.model.CalendarEvent
import java.time.LocalDate

internal data class TimelineEventLayout(
    val event: CalendarEvent,
    val startMinute: Int,
    val endMinute: Int,
    val column: Int,
    val columnCount: Int
)

internal data class TimelineEventInterval(
    val event: CalendarEvent,
    val startMinute: Int,
    val endMinute: Int
)

internal fun calculateTimelineLayouts(
    events: List<CalendarEvent>,
    selectedDate: LocalDate
): List<TimelineEventLayout> {
    val dayStart = selectedDate.atStartOfDay()
    val nextDayStart = selectedDate.plusDays(1).atStartOfDay()

    val intervals = events
        .filterNot { it.isAllDay }
        .mapNotNull { event ->
            val clippedStart = maxOf(
                event.startDateTime,
                dayStart
            )

            val clippedEnd = minOf(
                event.endDateTime,
                nextDayStart
            )

            if (!clippedStart.isBefore(clippedEnd)) {
                return@mapNotNull null
            }

            TimelineEventInterval(
                event = event,
                startMinute = java.time.Duration.between(
                    dayStart,
                    clippedStart
                ).toMinutes().toInt(),
                endMinute = java.time.Duration.between(
                    dayStart,
                    clippedEnd
                ).toMinutes().toInt()
            )
        }
        .sortedWith(
            compareBy<TimelineEventInterval> { it.startMinute }
                .thenByDescending { it.endMinute }
        )

    val result = mutableListOf<TimelineEventLayout>()
    val overlappingGroup = mutableListOf<TimelineEventInterval>()

    fun processGroup() {
        if (overlappingGroup.isEmpty()) return

        val columnEndTimes = mutableListOf<Int>()
        val assigned = mutableListOf<Pair<TimelineEventInterval, Int>>()

        overlappingGroup.forEach { interval ->
            val availableColumn = columnEndTimes.indexOfFirst {
                it <= interval.startMinute
            }

            val column = if (availableColumn == -1) {
                columnEndTimes.add(interval.endMinute)
                columnEndTimes.lastIndex
            } else {
                columnEndTimes[availableColumn] = interval.endMinute
                availableColumn
            }

            assigned.add(interval to column)
        }

        val columnCount = columnEndTimes.size

        assigned.forEach { (interval, column) ->
            result.add(
                TimelineEventLayout(
                    event = interval.event,
                    startMinute = interval.startMinute,
                    endMinute = interval.endMinute,
                    column = column,
                    columnCount = columnCount
                )
            )
        }

        overlappingGroup.clear()
    }

    var groupEndMinute = -1

    intervals.forEach { interval ->
        if (
            overlappingGroup.isNotEmpty() &&
            interval.startMinute >= groupEndMinute
        ) {
            processGroup()
            groupEndMinute = -1
        }

        overlappingGroup.add(interval)
        groupEndMinute = maxOf(
            groupEndMinute,
            interval.endMinute
        )
    }

    processGroup()

    return result.sortedBy { it.startMinute }
}
