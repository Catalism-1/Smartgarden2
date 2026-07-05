package com.example.tanamanpintar.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.tanamanpintar.data.local.converter.RoomTypeConverters
import com.example.tanamanpintar.data.local.dao.PlantDao
import com.example.tanamanpintar.data.local.dao.SensorLogDao
import com.example.tanamanpintar.data.local.dao.DeviceDao
import com.example.tanamanpintar.data.local.dao.WateringScheduleDao
import com.example.tanamanpintar.data.local.dao.WateringEventDao
import com.example.tanamanpintar.data.local.dao.CareScheduleDao
import com.example.tanamanpintar.data.local.entity.PlantEntity
import com.example.tanamanpintar.data.local.entity.SensorLogEntity
import com.example.tanamanpintar.data.local.entity.DeviceEntity
import com.example.tanamanpintar.data.local.entity.WateringScheduleEntity
import com.example.tanamanpintar.data.local.entity.WateringEventEntity
import com.example.tanamanpintar.data.local.entity.CareScheduleEntity

@Database(
    entities = [
        PlantEntity::class,
        SensorLogEntity::class,
        DeviceEntity::class,
        WateringScheduleEntity::class,
        WateringEventEntity::class,
        CareScheduleEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(RoomTypeConverters::class)
abstract class SmartGardenDatabase : RoomDatabase() {

    abstract fun plantDao(): PlantDao
    abstract fun sensorLogDao(): SensorLogDao
    abstract fun deviceDao(): DeviceDao
    abstract fun wateringScheduleDao(): WateringScheduleDao
    abstract fun wateringEventDao(): WateringEventDao
    abstract fun careScheduleDao(): CareScheduleDao

    companion object {
        @Volatile
        private var INSTANCE: SmartGardenDatabase? = null

        fun getDatabase(context: Context): SmartGardenDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SmartGardenDatabase::class.java,
                    "smart_garden_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
