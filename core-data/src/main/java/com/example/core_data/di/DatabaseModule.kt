package com.example.core_data.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.core_data.local.PlannerDatabase
import com.example.core_data.local.dao.CalendarEventDao
import com.example.core_data.local.dao.TaskDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE IF NOT EXISTS calendar_events (
                id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                title TEXT NOT NULL,
                description TEXT NOT NULL,
                startDateTime TEXT NOT NULL,
                endDateTime TEXT NOT NULL,
                isAllDay INTEGER NOT NULL,
                timeZoneId TEXT NOT NULL,
                location TEXT,
                colorArgb INTEGER,
                categoryId INTEGER,
                recurrenceRule TEXT,
                createdAt TEXT NOT NULL,
                updatedAt TEXT NOT NULL
            )
            """.trimIndent()
        )
    }
}

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        @ApplicationContext context: Context
    ): PlannerDatabase {
        return Room.databaseBuilder(
            context,
            PlannerDatabase::class.java,
            "planner_database"
        )
            .addMigrations(MIGRATION_1_2)
            .build()
    }

    @Provides
    fun provideTaskDao(
        database: PlannerDatabase
    ): TaskDao {
        return database.taskDao()
    }

    @Provides
    fun provideCalendarEventDao(
        database: PlannerDatabase
    ): CalendarEventDao {
        return database.calendarEventDao()
    }
}