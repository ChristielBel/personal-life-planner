package com.example.core_data.repository

import com.example.core_data.local.dao.TaskDao
import com.example.core_data.local.entity.TaskEntity
import com.example.core_data.mapper.toDomain
import com.example.core_data.mapper.toEntity
import com.example.core_domain.model.Task
import com.example.core_domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Instant
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao
) : TaskRepository {

    override fun getTasksForDate(date: String): Flow<List<Task>> {
        return taskDao.getTasksForDate(date).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun addTask(task: Task) {
        val now = Instant.now()

        val newTask = task.copy(
            createdAt = now,
            updatedAt = now
        )

        taskDao.insertTask(newTask.toEntity())
    }

    override suspend fun updateTask(task: Task) {
        val updatedTask = task.copy(
            updatedAt = Instant.now()
        )

        taskDao.updateTask(updatedTask.toEntity())
    }

    override suspend fun deleteTask(taskId: Long) {
        taskDao.deleteTask(taskId)
    }

    override suspend fun toggleTask(taskId: Long) {
        taskDao.toggleTask(taskId)
    }

    override suspend fun seedInitialTasksIfEmpty(date: String) {
        if (taskDao.isEmpty()) {
            val now = Instant.now().toString()

            taskDao.insertTasks(
                listOf(
                    TaskEntity(
                        title = "Составить план на неделю",
                        date = date,
                        createdAt = now,
                        updatedAt = now
                    ),
                    TaskEntity(
                        title = "Прочитать 20 страниц книги",
                        date = date,
                        createdAt = now,
                        updatedAt = now
                    ),
                    TaskEntity(
                        title = "Сделать утреннюю зарядку",
                        date = date,
                        createdAt = now,
                        updatedAt = now
                    ),
                    TaskEntity(
                        title = "Изучить английский язык",
                        date = date,
                        createdAt = now,
                        updatedAt = now
                    ),
                    TaskEntity(
                        title = "Разобрать рабочую почту",
                        date = date,
                        createdAt = now,
                        updatedAt = now
                    )
                )
            )
        }
    }
}
