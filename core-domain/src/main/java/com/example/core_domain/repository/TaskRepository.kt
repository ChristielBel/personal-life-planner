package com.example.core_domain.repository

import com.example.core_domain.model.Task
import kotlinx.coroutines.flow.Flow

interface TaskRepository {

    fun getTasksForDate(date: String): Flow<List<Task>>

    suspend fun addTask(task: Task)

    suspend fun updateTask(task: Task)

    suspend fun deleteTask(taskId: Long)

    suspend fun toggleTask(taskId: Long)

    suspend fun seedInitialTasksIfEmpty(date: String)
}