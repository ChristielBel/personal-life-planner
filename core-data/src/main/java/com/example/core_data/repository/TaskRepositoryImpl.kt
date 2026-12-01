package com.example.core_data.repository

import com.example.core_data.local.dao.TaskDao
import com.example.core_data.local.entity.TaskEntity
import com.example.core_data.mapper.toDomain
import com.example.core_data.mapper.toEntity
import com.example.core_domain.model.Task
import com.example.core_domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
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
        taskDao.insertTask(task.toEntity())
    }

    override suspend fun updateTask(task: Task) {
        taskDao.updateTask(task.toEntity())
    }

    override suspend fun deleteTask(taskId: Long) {
        taskDao.deleteTask(taskId)
    }

    override suspend fun toggleTask(taskId: Long) {
        taskDao.toggleTask(taskId)
    }

    override suspend fun seedInitialTasksIfEmpty(date: String) {
        if (taskDao.isEmpty()) {
            taskDao.insertTasks(
                listOf(
                    TaskEntity(
                        title = "Составить план на неделю",
                        date = date
                    ),
                    TaskEntity(
                        title = "Прочитать 20 страниц книги",
                        date = date
                    ),
                    TaskEntity(
                        title = "Сделать утреннюю зарядку",
                        date = date
                    ),
                    TaskEntity(
                        title = "Изучить английский язык",
                        date = date
                    ),
                    TaskEntity(
                        title = "Разобрать рабочую почту",
                        date = date
                    )
                )
            )
        }
    }
}