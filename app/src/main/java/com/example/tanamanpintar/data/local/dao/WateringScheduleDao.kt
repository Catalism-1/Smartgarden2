package com.example.tanamanpintar.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tanamanpintar.data.local.entity.WateringScheduleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WateringScheduleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchedule(schedule: WateringScheduleEntity): Long

    @Update
    suspend fun updateSchedule(schedule: WateringScheduleEntity): Int

    @Query("SELECT * FROM watering_schedules WHERE plantId = :plantId")
    fun getScheduleByPlantFlow(plantId: Long): Flow<List<WateringScheduleEntity>>

    @Delete
    suspend fun deleteSchedule(schedule: WateringScheduleEntity): Int
}
