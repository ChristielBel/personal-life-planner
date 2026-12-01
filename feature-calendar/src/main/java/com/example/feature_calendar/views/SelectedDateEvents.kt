package com.example.feature_calendar.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.core_design.ui.components.common.PlannerEmptyState
import com.example.core_design.ui.components.common.PlannerSectionHeader
import com.example.core_domain.model.CalendarEvent
import com.example.feature_calendar.components.EventRow
import com.example.feature_calendar.utils.occursOn
import com.example.localization.Strings
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
internal fun SelectedDateEvents(
    selectedDate: LocalDate,
    events: List<CalendarEvent>,
    onEventClick: (Long) -> Unit,
    locale: Locale
) {
    val dayEvents = events
        .filter { event -> event.occursOn(selectedDate) }
        .sortedBy { it.startDateTime }

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PlannerSectionHeader(
            title = stringResource(id = Strings.Calendar.EVENTS_TITLE),
            subtitle = selectedDate.format(
                DateTimeFormatter.ofPattern("d MMMM", locale)
            )
        )

        if (dayEvents.isEmpty()) {
            PlannerEmptyState(
                title = stringResource(id = Strings.Calendar.NO_EVENTS_TITLE),
                description = stringResource(id = Strings.Calendar.NO_EVENTS_DESC)
            )
        } else {
            dayEvents.forEach { event ->
                EventRow(
                    event = event,
                    onClick = {
                        onEventClick(event.id)
                    },
                    locale = locale
                )
            }
        }
    }
}