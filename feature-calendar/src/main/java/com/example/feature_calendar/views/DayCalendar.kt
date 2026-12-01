package com.example.feature_calendar.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core_design.ui.components.common.PlannerDivider
import com.example.core_design.ui.locale.LocalTimeFormat
import com.example.core_design.ui.locale.TimeFormat
import com.example.core_domain.model.CalendarEvent
import com.example.feature_calendar.components.EventRow
import com.example.feature_calendar.utils.calculateTimelineLayouts
import com.example.feature_calendar.utils.formatCalendarDateTime
import com.example.feature_calendar.utils.formatCalendarHour
import com.example.feature_calendar.utils.formatCalendarTime
import com.example.localization.Strings
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
internal fun DayCalendar(
    selectedDate: LocalDate,
    events: List<CalendarEvent>,
    onEventClick: (Long) -> Unit,
    locale: Locale
) {
    val timeFormat = LocalTimeFormat.current
    val is24Hour = timeFormat == TimeFormat.HOUR_24

    val dayEvents = events.filter { event ->
        val dayStart = selectedDate.atStartOfDay()
        val nextDayStart = selectedDate.plusDays(1).atStartOfDay()

        event.startDateTime.isBefore(nextDayStart) &&
                event.endDateTime.isAfter(dayStart)
    }

    val allDayEvents = dayEvents.filter { it.isAllDay }

    val timelineLayouts = calculateTimelineLayouts(
        events = dayEvents,
        selectedDate = selectedDate
    )

    val dateTitle = selectedDate.format(
        DateTimeFormatter.ofPattern("EEEE, d MMMM", locale)
    ).replaceFirstChar { it.uppercase(locale) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(max = 480.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = dateTitle,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        if (allDayEvents.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(id = Strings.Calendar.ALL_DAY),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            allDayEvents.forEach { event ->
                EventRow(
                    event = event,
                    onClick = {
                        onEventClick(event.id)
                    },
                    locale = locale
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        val hourHeight = 64.dp
        val timelineHeight = hourHeight * 24
        val timeLabelWidth = 52.dp

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(timelineHeight)
        ) {
            Column(
                modifier = Modifier.width(timeLabelWidth)
            ) {
                repeat(24) { hour ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(hourHeight),
                        contentAlignment = Alignment.TopStart
                    ) {
                        Text(
                            text = formatCalendarHour(
                                hour = hour,
                                locale = locale,
                                is24Hour = is24Hour
                            ),
                            modifier = Modifier.padding(top = 2.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }

            BoxWithConstraints(
                modifier = Modifier
                    .weight(1f)
                    .height(timelineHeight)
            ) {
                val timelineWidth = maxWidth

                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    repeat(24) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(hourHeight)
                        ) {
                            PlannerDivider()
                        }
                    }
                }

                timelineLayouts.forEach { layout ->
                    val columnWidth =
                        timelineWidth / layout.columnCount

                    val eventHeight =
                        ((layout.endMinute - layout.startMinute) * hourHeight.value / 60f).dp

                    val eventOffsetY =
                        (layout.startMinute / 60f * hourHeight.value).dp

                    val eventOffsetX =
                        columnWidth * layout.column

                    val startLabel = if (
                        layout.event.startDateTime.toLocalDate() < selectedDate
                    ) {
                        formatCalendarHour(
                            hour = 0,
                            locale = locale,
                            is24Hour = is24Hour
                        )
                    } else {
                        formatCalendarTime(
                            dateTime = layout.event.startDateTime,
                            locale = locale,
                            is24Hour = is24Hour
                        )
                    }

                    val endLabel = if (
                        layout.event.endDateTime.toLocalDate() > selectedDate
                    ) {
                        formatCalendarDateTime(
                            dateTime = layout.event.endDateTime,
                            locale = locale,
                            is24Hour = is24Hour
                        )
                    } else {
                        formatCalendarTime(
                            dateTime = layout.event.endDateTime,
                            locale = locale,
                            is24Hour = is24Hour
                        )
                    }

                    Surface(
                        modifier = Modifier
                            .offset(
                                x = eventOffsetX,
                                y = eventOffsetY
                            )
                            .width(columnWidth - 4.dp)
                            .height(eventHeight)
                            .clickable {
                                onEventClick(layout.event.id)
                            },
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = layout.event.title,
                                modifier = Modifier.weight(1f),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = if (eventHeight < 24.dp) 8.sp else 10.sp,
                                    lineHeight = 10.sp
                                ),
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )

                            Text(
                                text = stringResource(
                                    id = Strings.Calendar.TIME_RANGE_COMPACT,
                                    startLabel,
                                    endLabel
                                ),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontSize = if (eventHeight < 24.dp) 7.sp else 9.sp,
                                    lineHeight = 9.sp
                                ),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                maxLines = 1,
                                softWrap = false
                            )
                        }
                    }
                }
            }
        }
    }
}
