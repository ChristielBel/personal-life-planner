package com.example.feature_home

import java.time.LocalDate

data class HomeState(
    val date: LocalDate = LocalDate.now(),
    val greeting: String = "Добрый день!",
    val tasks: List<HomeTask> = emptyList(),
    val events: List<HomeCalendarEvent> = emptyList(),
    val habits: List<HomeHabit> = emptyList(),
    val activeGoal: HomeGoal? = null,
    val monthlyBudget: Double? = null,
    val dailyNote: String = "",
    val isLoading: Boolean = false,
    val isTaskDialogVisible: Boolean = false,
    val editingTaskId: Long? = null,
    val taskTitle: String = "",
    val taskDate: String = LocalDate.now().toString(),
    val taskToDelete: HomeTask? = null
)

data class HomeTask(
    val id: Long,
    val title: String,
    val isCompleted: Boolean,
    val date: String = LocalDate.now().toString()
)

data class HomeCalendarEvent(
    val id: Int,
    val time: String,
    val title: String,
    val description: String
)

data class HomeHabit(
    val id: Int,
    val title: String,
    val isCompleted: Boolean
)

data class HomeGoal(
    val title: String,
    val progress: Float,
    val nextStep: String
)