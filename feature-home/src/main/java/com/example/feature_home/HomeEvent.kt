package com.example.feature_home

sealed class HomeEvent {

    class ToggleTask(val id: Long) : HomeEvent()
    class RequestDeleteTask(val id: Long) : HomeEvent()
    object ConfirmDeleteTask : HomeEvent()
    object CancelDeleteTask : HomeEvent()

    class ToggleHabit(val id: Int) : HomeEvent()
    class UpdateNote(val value: String) : HomeEvent()

    object AddTask : HomeEvent()
    class EditTask(val id: Long) : HomeEvent()
    object SaveTask : HomeEvent()
    object CloseTaskDialog : HomeEvent()

    class UpdateTaskTitle(val value: String) : HomeEvent()
    class UpdateTaskDate(val value: String) : HomeEvent()

    object AddEvent : HomeEvent()
    object AddNote : HomeEvent()
    object AddExpense : HomeEvent()
}
