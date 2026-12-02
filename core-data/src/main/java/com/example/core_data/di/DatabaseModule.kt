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

// Миграция 1 → 2: добавление таблицы календарных событий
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

// Миграция 2 → 3: расширение таблицы задач
private val MIGRATION_2_3 = object : Migration(2, 3) {

    override fun migrate(db: SupportSQLiteDatabase) {

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN description TEXT NOT NULL DEFAULT ''
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN deadline TEXT
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN startTime TEXT
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN endTime TEXT
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN priority TEXT NOT NULL DEFAULT 'MEDIUM'
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN categoryId INTEGER
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN reminderDateTime TEXT
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN recurrenceRule TEXT
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN createdAt TEXT NOT NULL DEFAULT '1970-01-01T00:00:00Z'
            """.trimIndent()
        )

        db.execSQL(
            """
            ALTER TABLE tasks
            ADD COLUMN updatedAt TEXT NOT NULL DEFAULT '1970-01-01T00:00:00Z'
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
            .addMigrations(
                MIGRATION_1_2,
                MIGRATION_2_3
            )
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
