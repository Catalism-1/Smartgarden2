package com.example.tanamanpintar.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tanamanpintar.data.local.entity.SensorLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SensorLogDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSensorLog(log: SensorLogEntity): Long

    @Query("SELECT * FROM sensor_logs WHERE plantId = :plantId ORDER BY recordedAt DESC LIMIT 1")
    fun getLatestSensorLogFlow(plantId: Long): Flow<SensorLogEntity?>

    @Query("SELECT * FROM sensor_logs WHERE plantId = :plantId ORDER BY recordedAt DESC LIMIT :limit")
    fun getSensorLogsByPlantFlow(plantId: Long, limit: Int): Flow<List<SensorLogEntity>>

    @Query("SELECT * FROM sensor_logs WHERE plantId = :plantId AND recordedAt BETWEEN :startTime AND :endTime ORDER BY recordedAt ASC")
    suspend fun getSensorLogsBetween(plantId: Long, startTime: Long, endTime: Long): List<SensorLogEntity>

    @Query("DELETE FROM sensor_logs WHERE recordedAt < :beforeTimestamp")
    suspend fun deleteOldLogs(beforeTimestamp: Long): Int
}
