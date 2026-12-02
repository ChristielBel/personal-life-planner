package com.example.core_data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val title: String,

    val isCompleted: Boolean = false,

    val date: String,

    @ColumnInfo(defaultValue = "''")
    val description: String = "",

    val deadline: String? = null,

    val startTime: String? = null,

    val endTime: String? = null,

    @ColumnInfo(defaultValue = "'MEDIUM'")
    val priority: String = "MEDIUM",

    val categoryId: Long? = null,

    val reminderDateTime: String? = null,

    val recurrenceRule: String? = null,

    @ColumnInfo(defaultValue = "'1970-01-01T00:00:00Z'")
    val createdAt: String = "1970-01-01T00:00:00Z",

    @ColumnInfo(defaultValue = "'1970-01-01T00:00:00Z'")
    val updatedAt: String = "1970-01-01T00:00:00Z"
)