package com.example.feature_calendar.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.core_design.ui.components.buttons.PlannerButton
import com.example.core_design.ui.components.buttons.PlannerButtonStyle
import com.example.core_design.ui.components.dialogs.PlannerDialog
import com.example.core_design.ui.components.inputs.PlannerCheckbox
import com.example.core_design.ui.components.inputs.PlannerDatePicker
import com.example.core_design.ui.components.inputs.PlannerTextField
import com.example.core_design.ui.components.inputs.PlannerTimePickerField
import com.example.core_design.ui.theme.Spacing
import com.example.feature_calendar.CalendarState
import com.example.feature_calendar.CalendarUiEvent
import com.example.localization.Strings
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
internal fun CalendarEventDialog(
    state: CalendarState,
    onEvent: (CalendarUiEvent) -> Unit,
    locale: Locale
) {
    val isEditing = state.editingEventId != null

    PlannerDialog(
        title = if (isEditing) {
            stringResource(id = Strings.Calendar.DIALOG_EDIT_TITLE)
        } else {
            stringResource(id = Strings.Calendar.DIALOG_NEW_TITLE)
        },
        description = if (isEditing) {
            stringResource(id = Strings.Calendar.DIALOG_EDIT_DESC)
        } else {
            stringResource(id = Strings.Calendar.DIALOG_NEW_DESC)
        },
        confirmText = stringResource(id = Strings.Common.SAVE),
        dismissText = stringResource(id = Strings.Common.CANCEL),
        confirmEnabled = state.eventTitle.isNotBlank(),
        onConfirm = {
            onEvent(CalendarUiEvent.SaveEvent)
        },
        onDismiss = {
            onEvent(CalendarUiEvent.CloseEventDialog)
        },
        content = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(Spacing.md)
            ) {
                PlannerTextField(
                    value = state.eventTitle,
                    onValueChange = {
                        onEvent(
                            CalendarUiEvent.UpdateEventTitle(it)
                        )
                    },
                    label = stringResource(id = Strings.Calendar.FIELD_TITLE),
                    placeholder = stringResource(id = Strings.Calendar.FIELD_TITLE_PLACEHOLDER)
                )

                PlannerDatePicker(
                    selectedDate = runCatching {
                        LocalDate.parse(state.eventDate)
                    }.getOrNull(),
                    onDateSelected = { date ->
                        onEvent(
                            CalendarUiEvent.UpdateEventDate(date.toString())
                        )
                    },
                    label = stringResource(id = Strings.Calendar.FIELD_DATE),
                    modifier = Modifier.fillMaxWidth(),
                    selectedDateLabel = runCatching {
                        LocalDate.parse(state.eventDate).format(
                            DateTimeFormatter.ofPattern("d MMMM yyyy", locale)
                        )
                    }.getOrNull()
                )

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.medium,
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    PlannerCheckbox(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp),
                        checked = state.eventIsAllDay,
                        onCheckedChange = {
                            onEvent(
                                CalendarUiEvent.UpdateEventIsAllDay(it)
                            )
                        },
                        label = stringResource(id = Strings.Calendar.FIELD_ALL_DAY)
                    )
                }

                if (!state.eventIsAllDay) {
                    PlannerTimePickerField(
                        value = state.eventStartTime,
                        onTimeSelected = {
                            onEvent(
                                CalendarUiEvent.UpdateEventStartTime(it)
                            )
                        },
                        label = stringResource(
                            id = Strings.Calendar.FIELD_START_TIME
                        )
                    )

                    PlannerTimePickerField(
                        value = state.eventEndTime,
                        onTimeSelected = {
                            onEvent(
                                CalendarUiEvent.UpdateEventEndTime(it)
                            )
                        },
                        label = stringResource(
                            id = Strings.Calendar.FIELD_END_TIME
                        )
                    )
                }

                PlannerTextField(
                    value = state.eventLocation,
                    onValueChange = {
                        onEvent(
                            CalendarUiEvent.UpdateEventLocation(it)
                        )
                    },
                    label = stringResource(id = Strings.Calendar.FIELD_LOCATION),
                    placeholder = stringResource(id = Strings.Calendar.FIELD_LOCATION_PLACEHOLDER)
                )

                PlannerTextField(
                    value = state.eventDescription,
                    onValueChange = {
                        onEvent(
                            CalendarUiEvent.UpdateEventDescription(it)
                        )
                    },
                    modifier = Modifier.heightIn(min = 112.dp),
                    label = stringResource(id = Strings.Calendar.FIELD_DESCRIPTION),
                    placeholder = stringResource(id = Strings.Calendar.FIELD_DESCRIPTION_PLACEHOLDER),
                    singleLine = false
                )

                state.errorMessage?.let { message ->
                    Text(
                        text = message,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                if (isEditing) {
                    PlannerButton(
                        text = stringResource(id = Strings.Calendar.DELETE_EVENT_BUTTON),
                        onClick = {
                            onEvent(
                                CalendarUiEvent.RequestDeleteEvent(state.editingEventId)
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        style = PlannerButtonStyle.DESTRUCTIVE
                    )
                }
            }
        }
    )
}
