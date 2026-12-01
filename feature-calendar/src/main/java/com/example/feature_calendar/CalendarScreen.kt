package com.example.feature_calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.core_design.ui.components.buttons.PlannerButton
import com.example.core_design.ui.components.common.PlannerDivider
import com.example.core_design.ui.components.dialogs.PlannerConfirmDialog
import com.example.core_design.ui.locale.LocalAppLocale
import com.example.core_design.ui.locale.LocalTimeFormat
import com.example.core_design.ui.locale.TimeFormat
import com.example.feature_calendar.components.CalendarEventDialog
import com.example.feature_calendar.components.CalendarHeader
import com.example.feature_calendar.components.CalendarModeSelector
import com.example.feature_calendar.utils.formatCalendarDate
import com.example.feature_calendar.utils.formatCalendarTimeRange
import com.example.feature_calendar.views.DayCalendar
import com.example.feature_calendar.views.MonthCalendar
import com.example.feature_calendar.views.SelectedDateEvents
import com.example.feature_calendar.views.WeekCalendar
import com.example.localization.Strings

@Composable
fun CalendarScreen(
    modifier: Modifier = Modifier,
    viewModel: CalendarViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val locale = LocalAppLocale.current
    val timeFormat = LocalTimeFormat.current
    val is24Hour = timeFormat == TimeFormat.HOUR_24

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        CalendarHeader(
            selectedDate = state.selectedDate,
            viewMode = state.viewMode,
            onPrevious = {
                viewModel.onEvent(CalendarUiEvent.PreviousPeriod)
            },
            onNext = {
                viewModel.onEvent(CalendarUiEvent.NextPeriod)
            },
            onToday = {
                viewModel.onEvent(CalendarUiEvent.GoToToday)
            },
            locale = locale
        )

        Spacer(modifier = Modifier.height(12.dp))

        PlannerButton(
            text = stringResource(id = Strings.Common.ADD_EVENT),
            onClick = {
                viewModel.onEvent(CalendarUiEvent.OpenCreateDialog)
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        CalendarModeSelector(
            selectedMode = state.viewMode,
            onModeSelected = {
                viewModel.onEvent(CalendarUiEvent.ChangeViewMode(it))
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (state.viewMode) {
            CalendarViewMode.MONTH -> {
                MonthCalendar(
                    selectedDate = state.selectedDate,
                    events = state.events,
                    onDateSelected = {
                        viewModel.onEvent(CalendarUiEvent.SelectDate(it))
                    }
                )
            }

            CalendarViewMode.WEEK -> {
                WeekCalendar(
                    selectedDate = state.selectedDate,
                    events = state.events,
                    onDateSelected = {
                        viewModel.onEvent(CalendarUiEvent.SelectDate(it))
                    },
                    locale = locale
                )
            }

            CalendarViewMode.DAY -> {
                DayCalendar(
                    selectedDate = state.selectedDate,
                    events = state.events,
                    onEventClick = { eventId ->
                        viewModel.onEvent(
                            CalendarUiEvent.OpenEditDialog(eventId)
                        )
                    },
                    locale = locale
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        PlannerDivider()
        Spacer(modifier = Modifier.height(12.dp))

        if (state.isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (state.viewMode != CalendarViewMode.DAY) {
            SelectedDateEvents(
                selectedDate = state.selectedDate,
                events = state.events,
                onEventClick = { eventId ->
                    viewModel.onEvent(
                        CalendarUiEvent.OpenEditDialog(eventId)
                    )
                },
                locale = locale
            )
        }

        state.errorMessage?.let { message ->
            Text(
                text = message,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }

    if (state.isEventDialogVisible) {
        CalendarEventDialog(
            state = state,
            onEvent = viewModel::onEvent,
            locale = locale
        )
    }

    state.eventToDelete?.let { event ->
        val eventDate = formatCalendarDate(
            date = event.startDateTime.toLocalDate(),
            locale = locale
        )

        val eventTime = if (event.isAllDay) {
            stringResource(Strings.Calendar.ALL_DAY)
        } else {
            formatCalendarTimeRange(
                startDateTime = event.startDateTime,
                endDateTime = event.endDateTime,
                locale = locale,
                is24Hour = is24Hour
            )
        }

        val eventDetails = buildString {
            append(event.title)
            append("\n")
            append(eventDate)
            append("\n")
            append(eventTime)

            event.location
                ?.takeIf { it.isNotBlank() }
                ?.let {
                    append("\n")
                    append(it)
                }
        }

        PlannerConfirmDialog(
            title = stringResource(
                id = Strings.Calendar.DELETE_EVENT_TITLE
            ),
            message = stringResource(
                id = Strings.Calendar.DELETE_EVENT_DESC
            ) + "\n\n" + eventDetails,
            confirmText = stringResource(
                id = Strings.Common.DELETE
            ),
            dismissText = stringResource(
                id = Strings.Common.CANCEL
            ),
            onConfirm = {
                viewModel.onEvent(
                    CalendarUiEvent.ConfirmDeleteEvent
                )
            },
            onDismiss = {
                viewModel.onEvent(
                    CalendarUiEvent.CancelDeleteEvent
                )
            }
        )
    }
}
