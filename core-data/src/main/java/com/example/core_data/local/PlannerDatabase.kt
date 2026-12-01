package com.example.core_data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.core_data.local.dao.CalendarEventDao
import com.example.core_data.local.dao.TaskDao
import com.example.core_data.local.entity.CalendarEventEntity
import com.example.core_data.local.entity.TaskEntity

@Database(
    entities = [
        TaskEntity::class,
        CalendarEventEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class PlannerDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao

    abstract fun calendarEventDao(): CalendarEventDao
}