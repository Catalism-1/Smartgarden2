package com.example.tanamanpintar.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tanamanpintar.data.local.entity.WateringEventEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WateringEventDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWateringEvent(event: WateringEventEntity): Long

    @Query("SELECT * FROM watering_events WHERE plantId = :plantId ORDER BY createdAt DESC LIMIT :limit")
    fun getRecentEventsByPlantFlow(plantId: Long, limit: Int): Flow<List<WateringEventEntity>>

    @Query("SELECT * FROM watering_events WHERE plantId = :plantId ORDER BY createdAt DESC LIMIT 1")
    fun getLatestEventByPlantFlow(plantId: Long): Flow<WateringEventEntity?>
}
