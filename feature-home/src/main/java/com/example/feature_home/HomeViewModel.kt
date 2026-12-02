package com.example.feature_home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_domain.model.Task
import com.example.core_domain.usecase.tasks.AddTaskUseCase
import com.example.core_domain.usecase.tasks.DeleteTaskUseCase
import com.example.core_domain.usecase.tasks.GetTasksUseCase
import com.example.core_domain.usecase.tasks.SeedInitialTasksUseCase
import com.example.core_domain.usecase.tasks.ToggleTaskUseCase
import com.example.core_domain.usecase.tasks.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val toggleTaskUseCase: ToggleTaskUseCase,
    private val seedInitialTasksUseCase: SeedInitialTasksUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        HomeState(
            events = listOf(
                HomeCalendarEvent(1, "09:00", "Английский", "Обучение · 45 минут"),
                HomeCalendarEvent(2, "14:00", "Встреча", "Обсуждение планов")
            ),
            habits = listOf(
                HomeHabit(1, "Выпить 2 литра воды", false),
                HomeHabit(2, "Утренняя зарядка", false),
                HomeHabit(3, "Чтение 20 минут", false)
            ),
            activeGoal = HomeGoal(
                "Английский до уровня B2",
                0.45f,
                "Пройти один урок"
            ),
            monthlyBudget = 850.0,
            dailyNote = "Каждый большой результат начинается с маленького шага.",
            isLoading = true
        )
    )

    val uiState: StateFlow<HomeState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            seedInitialTasksUseCase(LocalDate.now().toString())
            observeTasks()
        }
    }

    private fun observeTasks() {
        viewModelScope.launch {
            getTasksUseCase(LocalDate.now().toString()).collect { tasks ->
                _uiState.update { state ->
                    state.copy(
                        tasks = tasks.map { task ->
                            HomeTask(
                                id = task.id,
                                title = task.title,
                                isCompleted = task.isCompleted,
                                date = task.date
                            )
                        },
                        isLoading = false
                    )
                }
            }
        }
    }

    fun onEvent(event: HomeEvent) {
        when (event) {

            is HomeEvent.ToggleTask -> {
                viewModelScope.launch {
                    toggleTaskUseCase(event.id)
                }
            }

            is HomeEvent.RequestDeleteTask -> {
                val task = _uiState.value.tasks.find { it.id == event.id }

                _uiState.update {
                    it.copy(taskToDelete = task)
                }
            }

            HomeEvent.ConfirmDeleteTask -> {
                val taskId = _uiState.value.taskToDelete?.id ?: return

                viewModelScope.launch {
                    deleteTaskUseCase(taskId)

                    _uiState.update {
                        it.copy(taskToDelete = null)
                    }
                }
            }

            HomeEvent.CancelDeleteTask -> {
                _uiState.update {
                    it.copy(taskToDelete = null)
                }
            }

            is HomeEvent.EditTask -> {
                val task = _uiState.value.tasks.find { it.id == event.id }

                if (task != null) {
                    _uiState.update {
                        it.copy(
                            isTaskDialogVisible = true,
                            editingTaskId = task.id,
                            taskTitle = task.title,
                            taskDate = task.date
                        )
                    }
                }
            }

            HomeEvent.AddTask -> {
                _uiState.update {
                    it.copy(
                        isTaskDialogVisible = true,
                        editingTaskId = null,
                        taskTitle = "",
                        taskDate = LocalDate.now().toString()
                    )
                }
            }

            is HomeEvent.UpdateTaskTitle -> {
                _uiState.update {
                    it.copy(taskTitle = event.value)
                }
            }

            is HomeEvent.UpdateTaskDate -> {
                _uiState.update {
                    it.copy(taskDate = event.value)
                }
            }

            HomeEvent.SaveTask -> {
                val state = _uiState.value
                val title = state.taskTitle.trim()

                if (title.isBlank()) return

                val date = try {
                    LocalDate.parse(state.taskDate).toString()
                } catch (_: Exception) {
                    return
                }

                viewModelScope.launch {
                    val taskId = state.editingTaskId

                    if (taskId == null) {
                        addTaskUseCase(title, date)
                    } else {
                        val existingTask = state.tasks.find { it.id == taskId }

                        if (existingTask != null) {
                            updateTaskUseCase(
                                Task(
                                    id = existingTask.id,
                                    title = title,
                                    isCompleted = existingTask.isCompleted,
                                    date = date
                                )
                            )
                        }
                    }

                    closeTaskDialog()
                }
            }

            HomeEvent.CloseTaskDialog -> {
                closeTaskDialog()
            }

            is HomeEvent.ToggleHabit -> {
                _uiState.update { state ->
                    state.copy(
                        habits = state.habits.map { habit ->
                            if (habit.id == event.id) {
                                habit.copy(isCompleted = !habit.isCompleted)
                            } else {
                                habit
                            }
                        }
                    )
                }
            }

            is HomeEvent.UpdateNote -> {
                _uiState.update {
                    it.copy(dailyNote = event.value)
                }
            }

            HomeEvent.AddEvent -> Unit
            HomeEvent.AddNote -> Unit
            HomeEvent.AddExpense -> Unit
        }
    }

    private fun closeTaskDialog() {
        _uiState.update {
            it.copy(
                isTaskDialogVisible = false,
                editingTaskId = null,
                taskTitle = "",
                taskDate = LocalDate.now().toString()
            )
        }
    }
}