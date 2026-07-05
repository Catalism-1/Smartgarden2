package com.example.tanamanpintar.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tanamanpintar.data.local.entity.DeviceEntity
import com.example.tanamanpintar.data.local.entity.GardenMode
import com.example.tanamanpintar.data.local.entity.PumpState
import kotlinx.coroutines.flow.Flow

@Dao
interface DeviceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDevice(device: DeviceEntity): Long

    @Update
    suspend fun updateDevice(device: DeviceEntity): Int

    @Query("SELECT * FROM devices WHERE plantId = :plantId LIMIT 1")
    fun getDeviceByPlantFlow(plantId: Long): Flow<DeviceEntity?>

    @Query("UPDATE devices SET isOnline = :isOnline, lastSeenAt = :lastSeenAt, updatedAt = :updatedAt WHERE id = :deviceId")
    suspend fun updateConnectionStatus(deviceId: Long, isOnline: Boolean, lastSeenAt: Long, updatedAt: Long): Int

    @Query("UPDATE devices SET pumpState = :pumpState, updatedAt = :updatedAt WHERE id = :deviceId")
    suspend fun updatePumpState(deviceId: Long, pumpState: PumpState, updatedAt: Long): Int

    @Query("UPDATE devices SET mode = :mode, updatedAt = :updatedAt WHERE id = :deviceId")
    suspend fun updateMode(deviceId: Long, mode: GardenMode, updatedAt: Long): Int
}
