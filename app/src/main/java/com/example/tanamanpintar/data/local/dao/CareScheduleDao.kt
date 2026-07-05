package com.example.tanamanpintar.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tanamanpintar.data.local.entity.CareScheduleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CareScheduleDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCareSchedule(schedule: CareScheduleEntity): Long

    @Update
    suspend fun updateCareSchedule(schedule: CareScheduleEntity): Int

    @Query("SELECT * FROM care_schedules WHERE plantId = :plantId ORDER BY scheduleDate ASC")
    fun getCareSchedulesByPlantFlow(plantId: Long): Flow<List<CareScheduleEntity>>

    @Query("SELECT * FROM care_schedules WHERE plantId = :plantId ORDER BY scheduleDate DESC LIMIT 1")
    fun getLatestCareScheduleFlow(plantId: Long): Flow<CareScheduleEntity?>

    @Delete
    suspend fun deleteCareSchedule(schedule: CareScheduleEntity): Int
}
