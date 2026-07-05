package com.example.tanamanpintar.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tanamanpintar.data.local.entity.PlantEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlantDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlant(plant: PlantEntity): Long

    @Update
    suspend fun updatePlant(plant: PlantEntity): Int

    @Query("SELECT * FROM plants WHERE isActive = 1 LIMIT 1")
    fun getActivePlantFlow(): Flow<PlantEntity?>

    @Query("SELECT * FROM plants WHERE isActive = 1 LIMIT 1")
    suspend fun getActivePlant(): PlantEntity?

    @Query("SELECT * FROM plants WHERE id = :id")
    suspend fun getPlantById(id: Long): PlantEntity?

    @Delete
    suspend fun deletePlant(plant: PlantEntity): Int
}
