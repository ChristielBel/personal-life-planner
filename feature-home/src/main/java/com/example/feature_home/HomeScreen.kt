package com.example.feature_home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.core_design.ui.components.cards.PlannerCard
import com.example.core_design.ui.components.common.PlannerActionTile
import com.example.core_design.ui.components.common.PlannerSectionHeader
import com.example.core_design.ui.components.dialogs.PlannerConfirmDialog
import com.example.core_design.ui.components.dialogs.PlannerDialog
import com.example.core_design.ui.components.indicators.PlannerProgressBar
import com.example.core_design.ui.components.lists.PlannerScheduleItem
import com.example.core_design.ui.components.lists.PlannerTaskItem
import com.example.core_design.ui.icons.PlannerIcons
import com.example.core_design.ui.locale.LocalAppLocale
import com.example.core_design.ui.theme.PersonalLifePlannerTheme
import com.example.core_design.ui.theme.Spacing
import com.example.localization.Strings
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.time.format.TextStyle as DateTextStyle

// ---------------------------------------------------------
// HOME SCREEN
// ---------------------------------------------------------

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val locale = LocalAppLocale.current

    HomeContent(
        state = state,
        onEvent = viewModel::onEvent,
        locale = locale,
        modifier = modifier
    )
}

@Composable
private fun HomeContent(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit,
    locale: Locale,
    modifier: Modifier = Modifier
) {
    val completedTasks = state.tasks.count { it.isCompleted }
    val completedHabits = state.habits.count { it.isCompleted }

    val taskProgress = if (state.tasks.isEmpty()) 0f
    else completedTasks.toFloat() / state.tasks.size

    val habitProgress = if (state.habits.isEmpty()) 0f
    else completedHabits.toFloat() / state.habits.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = Spacing.xl)
            .padding(
                top = Spacing.xl,
                bottom = Spacing.xxxl
            ),
        verticalArrangement = Arrangement.spacedBy(Spacing.xl)
    ) {
        HeaderSection(
            today = state.date,
            greeting = stringResource(Strings.Home.GREETING),
            locale = locale
        )

        WeeklyCalendar(today = state.date, locale = locale)

        // Главные приоритеты
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            PlannerSectionHeader(
                title = stringResource(Strings.Home.MAIN_TODAY),
                subtitle = stringResource(Strings.Home.MAIN_TODAY_SUBTITLE)
            )

            PlannerCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(Strings.Home.PRIORITIES),
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = stringResource(
                            Strings.Home.TASKS_PROGRESS,
                            completedTasks,
                            state.tasks.size
                        ),
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }

                PlannerProgressBar(taskProgress)

                if (state.tasks.isEmpty()) {
                    Text(
                        text = stringResource(Strings.Home.NO_TASKS),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                state.tasks.forEach { task ->
                    PlannerTaskItem(
                        title = task.title,
                        checked = task.isCompleted,
                        onCheckedChange = {
                            onEvent(HomeEvent.ToggleTask(task.id))
                        },
                        onEdit = {
                            onEvent(HomeEvent.EditTask(task.id))
                        },
                        onDelete = {
                            onEvent(HomeEvent.RequestDeleteTask(task.id))
                        },
                        completedLabel = if (task.isCompleted) {
                            stringResource(Strings.Home.TASK_COMPLETED)
                        } else {
                            null
                        }
                    )
                }
            }
        }

        // Расписание
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            PlannerSectionHeader(
                title = stringResource(Strings.Home.SCHEDULE),
                subtitle = stringResource(Strings.Home.SCHEDULE_SUBTITLE)
            )

            PlannerCard {
                if (state.events.isEmpty()) {
                    Text(
                        text = stringResource(Strings.Home.NO_EVENTS),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                state.events.forEachIndexed { index, event ->
                    if (index > 0) {
                        HorizontalDivider(
                            color = MaterialTheme.colorScheme.outline
                        )
                    }

                    PlannerScheduleItem(
                        time = event.time,
                        title = event.title,
                        subtitle = event.description,
                        accent = if (index % 2 == 0) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            MaterialTheme.colorScheme.tertiaryContainer
                        }
                    )
                }

                TextButton(
                    onClick = {
                        onEvent(HomeEvent.AddEvent)
                    }
                ) {
                    Text(
                        stringResource(Strings.Common.ADD_EVENT)
                    )
                }
            }
        }

        // Привычки
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            PlannerSectionHeader(
                title = stringResource(Strings.Home.HABITS),
                subtitle = stringResource(Strings.Home.HABITS_SUBTITLE)
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ) {
                Column(
                    modifier = Modifier.padding(Spacing.lg),
                    verticalArrangement = Arrangement.spacedBy(Spacing.md)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = stringResource(Strings.Home.HABITS_PROGRESS),
                            style = MaterialTheme.typography.titleMedium
                        )

                        Text(
                            text = stringResource(
                                Strings.Home.TASKS_PROGRESS,
                                completedHabits,
                                state.habits.size
                            ),
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    PlannerProgressBar(habitProgress)

                    if (state.habits.isEmpty()) {
                        Text(
                            text = stringResource(Strings.Home.NO_HABITS),
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    state.habits.forEach { habit ->
                        HabitItem(
                            title = habit.title,
                            checked = habit.isCompleted,
                            onCheckedChange = {
                                onEvent(HomeEvent.ToggleHabit(habit.id))
                            }
                        )
                    }
                }
            }
        }

        // Активная цель
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            PlannerSectionHeader(
                title = stringResource(Strings.Home.GOALS),
                subtitle = stringResource(Strings.Home.GOALS_SUBTITLE)
            )

            state.activeGoal?.let { goal ->
                PlannerCard {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = goal.title,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = stringResource(
                                Strings.Home.GOAL_PROGRESS,
                                (goal.progress * 100).toInt()
                            ),
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    PlannerProgressBar(goal.progress)

                    Text(
                        text = stringResource(
                            Strings.Home.NEXT_STEP,
                            goal.nextStep
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } ?: run {
                PlannerCard {
                    Text(
                        text = stringResource(Strings.Home.NO_ACTIVE_GOAL),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Финансы
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            PlannerSectionHeader(
                title = stringResource(Strings.Home.FINANCES),
                subtitle = stringResource(Strings.Home.FINANCES_SUBTITLE)
            )

            PlannerCard {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
                        Text(
                            text = stringResource(Strings.Home.BUDGET_BALANCE),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Text(
                            text = state.monthlyBudget?.let {
                                stringResource(
                                    Strings.Home.BUDGET_AMOUNT,
                                    "%.2f".format(locale, it)
                                )
                            } ?: stringResource(Strings.Home.BUDGET_NOT_SET),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        text = stringResource(Strings.Home.CURRENCY_EURO),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Text(
                    text = stringResource(Strings.Home.DEMO_DATA),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Заметка дня
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            PlannerSectionHeader(
                title = stringResource(Strings.Home.THOUGHT_OF_THE_DAY),
                subtitle = stringResource(Strings.Home.THOUGHT_OF_THE_DAY_SUBTITLE)
            )

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.tertiaryContainer,
                contentColor = MaterialTheme.colorScheme.onTertiaryContainer
            ) {
                Column(
                    modifier = Modifier.padding(Spacing.lg),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    Text(
                        text = stringResource(Strings.Home.NOTE_TITLE),
                        style = MaterialTheme.typography.titleMedium
                    )

                    OutlinedTextField(
                        value = state.dailyNote,
                        onValueChange = {
                            onEvent(HomeEvent.UpdateNote(it))
                        },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text(
                                stringResource(Strings.Home.NOTE_PLACEHOLDER)
                            )
                        },
                        minLines = 2,
                        maxLines = 4,
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedContainerColor = Color.Transparent
                        )
                    )
                }
            }
        }

        // Быстрое добавление
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            PlannerSectionHeader(
                title = stringResource(Strings.Home.QUICK_ADD),
                subtitle = stringResource(Strings.Home.QUICK_ADD_SUBTITLE)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    PlannerActionTile(
                        icon = PlannerIcons.Tasks,
                        label = stringResource(Strings.Home.QUICK_ADD_TASK),
                        modifier = Modifier.weight(1f),
                        onClick = { onEvent(HomeEvent.AddTask) }
                    )

                    PlannerActionTile(
                        icon = PlannerIcons.Events,
                        label = stringResource(Strings.Home.QUICK_ADD_EVENT),
                        modifier = Modifier.weight(1f),
                        onClick = { onEvent(HomeEvent.AddEvent) }
                    )

                    PlannerActionTile(
                        icon = PlannerIcons.Notes,
                        label = stringResource(Strings.Home.QUICK_ADD_NOTE),
                        modifier = Modifier.weight(1f),
                        onClick = { onEvent(HomeEvent.AddNote) }
                    )

                    PlannerActionTile(
                        icon = PlannerIcons.Finance,
                        label = stringResource(Strings.Home.QUICK_ADD_EXPENSE),
                        modifier = Modifier.weight(1f),
                        onClick = { onEvent(HomeEvent.AddExpense) }
                    )
                }
            }
        }
    }

    if (state.isTaskDialogVisible) {
        TaskDialog(
            state = state,
            onEvent = onEvent
        )
    }

    state.taskToDelete?.let { task ->
        PlannerConfirmDialog(
            title = stringResource(Strings.Task.DELETE_TITLE),
            message = stringResource(
                Strings.Task.DELETE_MESSAGE,
                task.title
            ),
            confirmText = stringResource(Strings.Common.DELETE),
            dismissText = stringResource(Strings.Task.DELETE_CANCEL),
            onConfirm = {
                onEvent(HomeEvent.ConfirmDeleteTask)
            },
            onDismiss = {
                onEvent(HomeEvent.CancelDeleteTask)
            }
        )
    }
}

@Composable
fun TaskDialog(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit
) {
    PlannerDialog(
        title = stringResource(
            if (state.editingTaskId == null) {
                Strings.Task.NEW
            } else {
                Strings.Task.EDIT
            }
        ),
        description = stringResource(Strings.Task.DESCRIPTION),
        onDismiss = {
            onEvent(HomeEvent.CloseTaskDialog)
        },
        confirmEnabled = state.taskTitle.isNotBlank(),
        onConfirm = {
            onEvent(HomeEvent.SaveTask)
        },
        content = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = state.taskTitle,
                    onValueChange = {
                        onEvent(HomeEvent.UpdateTaskTitle(it))
                    },
                    label = {
                        Text(stringResource(Strings.Task.TITLE))
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = state.taskDate,
                    onValueChange = {
                        onEvent(HomeEvent.UpdateTaskDate(it))
                    },
                    label = {
                        Text(stringResource(Strings.Task.DATE))
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    )
}

// ---------------------------------------------------------
// HEADER
// ---------------------------------------------------------

@Composable
private fun HeaderSection(
    today: LocalDate,
    greeting: String,
    locale: Locale
) {
    val date = today.format(
        DateTimeFormatter.ofPattern(
            "EEEE, d MMMM",
            locale
        )
    ).replaceFirstChar {
        it.titlecase(locale)
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Text(
                text = date.uppercase(locale),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Text(
                text = greeting,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = stringResource(Strings.Home.SUBTITLE),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Surface(
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.size(52.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = "M",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

// ---------------------------------------------------------
// WEEKLY CALENDAR
// ---------------------------------------------------------

@Composable
private fun WeeklyCalendar(
    today: LocalDate,
    locale: Locale
) {
    val monday = today.with(DayOfWeek.MONDAY)

    Column(
        verticalArrangement = Arrangement.spacedBy(Spacing.md)
    ) {
        PlannerSectionHeader(
            title = stringResource(Strings.Home.THIS_WEEK),
            subtitle = "${
                today.month.getDisplayName(DateTextStyle.FULL, locale)
                    .replaceFirstChar { it.titlecase(locale) }
            } ${today.year}"
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            (0..6).forEach { index ->
                val date = monday.plusDays(index.toLong())
                val isToday = date == today

                Surface(
                    modifier = Modifier.weight(1f),
                    shape = MaterialTheme.shapes.medium,
                    color = if (isToday) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.surface
                    },
                    border = if (isToday) {
                        null
                    } else {
                        BorderStroke(
                            1.dp,
                            MaterialTheme.colorScheme.outline
                        )
                    }
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = Spacing.md),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        Text(
                            text = date.dayOfWeek
                                .getDisplayName(DateTextStyle.SHORT, locale)
                                .take(2)
                                .uppercase(locale),
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isToday) {
                                MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f)
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )

                        Text(
                            text = date.dayOfMonth.toString(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isToday) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurface
                            }
                        )

                        Box(
                            modifier = Modifier
                                .size(5.dp)
                                .background(
                                    color = if (isToday) {
                                        MaterialTheme.colorScheme.onPrimary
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
}

// ---------------------------------------------------------
// HABIT ITEM
// ---------------------------------------------------------

@Composable
private fun HabitItem(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = MaterialTheme.colorScheme.primary,
                uncheckedColor = MaterialTheme.colorScheme.secondary
            )
        )

        Text(
            text = title,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = if (checked) "✓" else "○",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

// ---------------------------------------------------------
// PREVIEW
// ---------------------------------------------------------

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    PersonalLifePlannerTheme {
        HomeContent(
            state = HomeState(
                tasks = listOf(
                    HomeTask(1, "Подготовить план проекта", false),
                    HomeTask(2, "Заняться английским", true),
                    HomeTask(3, "Прочитать 20 страниц", false)
                ),
                events = listOf(
                    HomeCalendarEvent(
                        1,
                        "09:00",
                        "Английский",
                        "Обучение · 45 минут"
                    ),
                    HomeCalendarEvent(
                        2,
                        "14:00",
                        "Встреча",
                        "Обсуждение планов"
                    )
                ),
                habits = listOf(
                    HomeHabit(1, "Выпить 2 литра воды", false),
                    HomeHabit(2, "Утренняя зарядка", true),
                    HomeHabit(3, "Чтение 20 минут", false)
                ),
                activeGoal = HomeGoal(
                    "Английский до уровня B2",
                    0.45f,
                    "Пройти один урок"
                ),
                monthlyBudget = 850.0,
                dailyNote = "Каждый большой результат начинается с маленького шага."
            ),
            onEvent = {},
            locale = Locale.ENGLISH
        )
    }
}
