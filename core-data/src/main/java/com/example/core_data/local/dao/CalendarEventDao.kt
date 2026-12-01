package com.example.core_data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.core_data.local.entity.CalendarEventEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO для операций с событиями календаря.
 */
@Dao
interface CalendarEventDao {

    /**
     * Наблюдает за событиями, пересекающими указанный период.
     */
    @Query(
        """
        SELECT * FROM calendar_events
        WHERE startDateTime < :endDateTime
        AND endDateTime > :startDateTime
        ORDER BY startDateTime ASC
        """
    )
    fun observeEvents(
        startDateTime: String,
        endDateTime: String
    ): Flow<List<CalendarEventEntity>>

    /**
     * Получает событие по идентификатору.
     */
    @Query("SELECT * FROM calendar_events WHERE id = :id LIMIT 1")
    suspend fun getEventById(id: Long): CalendarEventEntity?

    /**
     * Вставляет новое событие или заменяет существующее.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: CalendarEventEntity): Long

    /**
     * Удаляет событие по идентификатору.
     */
    @Query("DELETE FROM calendar_events WHERE id = :id")
    suspend fun deleteEvent(id: Long)
}