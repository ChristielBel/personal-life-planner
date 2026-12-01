package com.example.feature_calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_domain.model.CalendarEvent
import com.example.core_domain.usecase.calendar.DeleteCalendarEventUseCase
import com.example.core_domain.usecase.calendar.GetCalendarEventsUseCase
import com.example.core_domain.usecase.calendar.SaveCalendarEventUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.ZoneId
import java.time.temporal.TemporalAdjusters
import javax.inject.Inject

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val getCalendarEvents: GetCalendarEventsUseCase,
    private val saveCalendarEvent: SaveCalendarEventUseCase,
    private val deleteCalendarEvent: DeleteCalendarEventUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CalendarState())
    val state: StateFlow<CalendarState> = _state.asStateFlow()

    private var eventsJob: Job? = null

    init {
        loadEvents()
    }

    fun onEvent(event: CalendarUiEvent) {
        when (event) {
            is CalendarUiEvent.SelectDate -> {
                _state.update { it.copy(selectedDate = event.date) }
                loadEvents()
            }

            is CalendarUiEvent.ChangeViewMode -> {
                _state.update { it.copy(viewMode = event.mode) }
                loadEvents()
            }

            CalendarUiEvent.PreviousPeriod -> changePeriod(-1)
            CalendarUiEvent.NextPeriod -> changePeriod(1)

            CalendarUiEvent.GoToToday -> {
                _state.update { it.copy(selectedDate = LocalDate.now()) }
                loadEvents()
            }

            CalendarUiEvent.OpenCreateDialog -> openCreateDialog()

            is CalendarUiEvent.OpenEditDialog -> openEditDialog(event.eventId)

            CalendarUiEvent.CloseEventDialog -> {
                _state.update {
                    it.copy(
                        isEventDialogVisible = false,
                        editingEventId = null,
                        errorMessage = null
                    )
                }
            }

            is CalendarUiEvent.UpdateEventTitle ->
                _state.update { it.copy(eventTitle = event.value) }

            is CalendarUiEvent.UpdateEventDescription ->
                _state.update { it.copy(eventDescription = event.value) }

            is CalendarUiEvent.UpdateEventDate ->
                _state.update { it.copy(eventDate = event.value) }

            is CalendarUiEvent.UpdateEventStartTime ->
                _state.update { it.copy(eventStartTime = event.value) }

            is CalendarUiEvent.UpdateEventEndTime ->
                _state.update { it.copy(eventEndTime = event.value) }

            is CalendarUiEvent.UpdateEventIsAllDay ->
                _state.update { it.copy(eventIsAllDay = event.value) }

            is CalendarUiEvent.UpdateEventLocation ->
                _state.update { it.copy(eventLocation = event.value) }

            CalendarUiEvent.SaveEvent -> saveEvent()

            is CalendarUiEvent.RequestDeleteEvent ->
                requestDeleteEvent(event.id)

            CalendarUiEvent.ConfirmDeleteEvent ->
                confirmDeleteEvent()

            CalendarUiEvent.CancelDeleteEvent ->
                _state.update {
                    it.copy(eventToDelete = null)
                }
        }
    }

    private fun openCreateDialog() {
        _state.update { current ->
            current.copy(
                isEventDialogVisible = true,
                editingEventId = null,
                eventTitle = "",
                eventDescription = "",
                eventDate = current.selectedDate.toString(),
                eventStartTime = "09:00",
                eventEndTime = "10:00",
                eventIsAllDay = false,
                eventLocation = "",
                errorMessage = null
            )
        }
    }

    private fun openEditDialog(eventId: Long) {
        val event = _state.value.events.find { it.id == eventId }

        if (event == null) {
            _state.update {
                it.copy(errorMessage = "Не удалось найти событие для редактирования")
            }
            return
        }

        _state.update {
            it.copy(
                isEventDialogVisible = true,
                editingEventId = event.id,
                eventTitle = event.title,
                eventDescription = event.description,
                eventDate = event.startDateTime.toLocalDate().toString(),
                eventStartTime = event.startDateTime.toLocalTime().toString().take(5),
                eventEndTime = event.endDateTime.toLocalTime().toString().take(5),
                eventIsAllDay = event.isAllDay,
                eventLocation = event.location.orEmpty(),
                errorMessage = null
            )
        }
    }

    private fun saveEvent() {
        val current = _state.value

        viewModelScope.launch {
            try {
                val title = current.eventTitle.trim()

                if (title.isBlank()) {
                    _state.update {
                        it.copy(errorMessage = "Введите название события")
                    }
                    return@launch
                }

                val date = LocalDate.parse(current.eventDate)

                val startDateTime: LocalDateTime
                val endDateTime: LocalDateTime

                if (current.eventIsAllDay) {
                    startDateTime = date.atStartOfDay()
                    endDateTime = date.plusDays(1).atStartOfDay()
                } else {
                    val startTime = LocalTime.parse(current.eventStartTime)
                    var endTime = LocalTime.parse(current.eventEndTime)

                    var endDate = date
                    if (!endTime.isAfter(startTime)) {
                        endDate = date.plusDays(1)
                    }

                    startDateTime = date.atTime(startTime)
                    endDateTime = endDate.atTime(endTime)
                }

                val existingEvent = current.editingEventId?.let { id ->
                    current.events.find { it.id == id }
                }

                val now = Instant.now()

                val calendarEvent = CalendarEvent(
                    id = existingEvent?.id ?: 0L,
                    title = title,
                    description = current.eventDescription.trim(),
                    startDateTime = startDateTime,
                    endDateTime = endDateTime,
                    isAllDay = current.eventIsAllDay,
                    timeZoneId = existingEvent?.timeZoneId ?: ZoneId.systemDefault().id,
                    location = current.eventLocation.trim().ifBlank { null },
                    colorArgb = existingEvent?.colorArgb,
                    categoryId = existingEvent?.categoryId,
                    recurrenceRule = existingEvent?.recurrenceRule,
                    createdAt = existingEvent?.createdAt ?: now,
                    updatedAt = now
                )

                saveCalendarEvent(calendarEvent)

                _state.update {
                    it.copy(
                        isEventDialogVisible = false,
                        editingEventId = null,
                        errorMessage = null
                    )
                }

                loadEvents()
            } catch (exception: Exception) {
                _state.update {
                    it.copy(
                        errorMessage = exception.message
                            ?: "Не удалось сохранить событие"
                    )
                }
            }
        }
    }

    private fun requestDeleteEvent(eventId: Long) {
        val event = _state.value.events.find { it.id == eventId }

        if (event == null) {
            _state.update {
                it.copy(errorMessage = "Не удалось найти событие для удаления")
            }
            return
        }

        _state.update {
            it.copy(
                isEventDialogVisible = false,
                editingEventId = null,
                eventToDelete = event,
                errorMessage = null
            )
        }
    }

    private fun confirmDeleteEvent() {
        val event = _state.value.eventToDelete ?: return

        viewModelScope.launch {
            try {
                deleteCalendarEvent(event.id)

                _state.update {
                    it.copy(
                        eventToDelete = null,
                        errorMessage = null
                    )
                }

                loadEvents()
            } catch (exception: Exception) {
                _state.update {
                    it.copy(
                        errorMessage = exception.message
                            ?: "Не удалось удалить событие"
                    )
                }
            }
        }
    }

    private fun changePeriod(direction: Int) {
        _state.update { current ->
            val newDate = when (current.viewMode) {
                CalendarViewMode.MONTH ->
                    current.selectedDate.plusMonths(direction.toLong())

                CalendarViewMode.WEEK ->
                    current.selectedDate.plusWeeks(direction.toLong())

                CalendarViewMode.DAY ->
                    current.selectedDate.plusDays(direction.toLong())
            }

            current.copy(selectedDate = newDate)
        }

        loadEvents()
    }

    private fun loadEvents() {
        val date = _state.value.selectedDate

        val startDate: LocalDate
        val endDate: LocalDate

        when (_state.value.viewMode) {
            CalendarViewMode.MONTH -> {
                startDate = date
                    .with(TemporalAdjusters.firstDayOfMonth())
                    .with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))

                endDate = date
                    .with(TemporalAdjusters.lastDayOfMonth())
                    .with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))
                    .plusDays(1)
            }

            CalendarViewMode.WEEK -> {
                startDate = date.with(
                    TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)
                )
                endDate = startDate.plusWeeks(1)
            }

            CalendarViewMode.DAY -> {
                startDate = date
                endDate = date.plusDays(1)
            }
        }

        eventsJob?.cancel()

        eventsJob = viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, errorMessage = null)
            }

            getCalendarEvents(startDate, endDate)
                .catch { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message
                                ?: "Не удалось загрузить события"
                        )
                    }
                }
                .collect { events ->
                    _state.update {
                        it.copy(
                            events = events,
                            isLoading = false
                        )
                    }
                }
        }
    }
}
