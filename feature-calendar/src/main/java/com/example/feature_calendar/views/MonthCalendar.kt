package com.example.feature_calendar.views

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.core_domain.model.CalendarEvent
import com.example.feature_calendar.utils.occursOn
import com.example.localization.Strings
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth

@Composable
internal fun MonthCalendar(
    selectedDate: LocalDate,
    events: List<CalendarEvent>,
    onDateSelected: (LocalDate) -> Unit
) {
    val yearMonth = YearMonth.from(selectedDate)
    val firstDay = yearMonth.atDay(1)
    val lastDay = yearMonth.atEndOfMonth()

    val startDate = firstDay.with(
        java.time.temporal.TemporalAdjusters.previousOrSame(
            DayOfWeek.MONDAY
        )
    )

    val endDate = lastDay.with(
        java.time.temporal.TemporalAdjusters.nextOrSame(
            DayOfWeek.SUNDAY
        )
    )

    val dates = generateSequence(startDate) { date ->
        if (date.isBefore(endDate)) date.plusDays(1) else null
    }.toList() + endDate

    val weekdays = listOf(
        stringResource(id = Strings.Calendar.WEEKDAY_MON),
        stringResource(id = Strings.Calendar.WEEKDAY_TUE),
        stringResource(id = Strings.Calendar.WEEKDAY_WED),
        stringResource(id = Strings.Calendar.WEEKDAY_THU),
        stringResource(id = Strings.Calendar.WEEKDAY_FRI),
        stringResource(id = Strings.Calendar.WEEKDAY_SAT),
        stringResource(id = Strings.Calendar.WEEKDAY_SUN)
    )

    Column {
        Row(modifier = Modifier.fillMaxWidth()) {
            weekdays.forEach { day ->
                Text(
                    text = day,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.labelMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp),
            userScrollEnabled = false
        ) {
            items(dates) { date ->
                val isSelected = date == selectedDate
                val isCurrentMonth = YearMonth.from(date) == yearMonth

                val hasEvents = events.any { event ->
                    event.occursOn(date)
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .clickable {
                            onDateSelected(date)
                        }
                        .padding(2.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .background(
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    Color.Transparent
                                },
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = date.dayOfMonth.toString(),
                            color = when {
                                isSelected ->
                                    MaterialTheme.colorScheme.onPrimary

                                !isCurrentMonth ->
                                    MaterialTheme.colorScheme.outline

                                else ->
                                    MaterialTheme.colorScheme.onSurface
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (isSelected) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Normal
                            }
                        )
                    }

                    Box(
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(4.dp)
                            .background(
                                color = if (hasEvents) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    Color.Transparent
                                },
                                shape = CircleShape
                            )
                    )
                }
            }
        }
    }
}
