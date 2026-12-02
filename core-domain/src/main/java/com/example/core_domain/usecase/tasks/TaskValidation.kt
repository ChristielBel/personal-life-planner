package com.example.core_domain.usecase.tasks

import com.example.core_domain.model.Task
import java.time.LocalDate

internal fun validateTask(task: Task) {
    require(task.title.isNotBlank()) {
        "Название задачи не может быть пустым"
    }

    require(runCatching {
        LocalDate.parse(task.date)
    }.isSuccess) {
        "Некорректная дата задачи"
    }

    require((task.startTime == null) == (task.endTime == null)) {
        "Необходимо указать время начала и окончания"
    }

    if (task.startTime != null && task.endTime != null) {
        require(task.endTime.isAfter(task.startTime)) {
            "Время окончания должно быть позже времени начала"
        }
    }

    require(
        task.deadline == null ||
                (task.startTime == null && task.endTime == null)
    ) {
        "Крайний срок нельзя совмещать с временным интервалом"
    }
}

internal fun validateTaskId(taskId: Long) {
    require(taskId > 0) {
        "Некорректный идентификатор задачи"
    }
}