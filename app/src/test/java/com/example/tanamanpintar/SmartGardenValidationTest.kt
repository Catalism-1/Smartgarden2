package com.example.tanamanpintar

import com.example.tanamanpintar.data.local.SmartGardenDatabase
import com.example.tanamanpintar.data.local.dao.*
import com.example.tanamanpintar.data.repository.SmartGardenRepository
import org.junit.Assert.*
import org.junit.Test

class SmartGardenValidationTest {

    private val fakeDatabase = object : SmartGardenDatabase() {
        override fun plantDao(): PlantDao = throw UnsupportedOperationException()
        override fun sensorLogDao(): SensorLogDao = throw UnsupportedOperationException()
        override fun deviceDao(): DeviceDao = throw UnsupportedOperationException()
        override fun wateringScheduleDao(): WateringScheduleDao = throw UnsupportedOperationException()
        override fun wateringEventDao(): WateringEventDao = throw UnsupportedOperationException()
        override fun careScheduleDao(): CareScheduleDao = throw UnsupportedOperationException()
        override fun clearAllTables() {}
        override fun createInvalidationTracker(): androidx.room.InvalidationTracker = throw UnsupportedOperationException()
        override fun createOpenHelper(config: androidx.room.DatabaseConfiguration): androidx.sqlite.db.SupportSQLiteOpenHelper = throw UnsupportedOperationException()
    }

    private val repository = SmartGardenRepository(fakeDatabase)

    @Test
    fun testValidateSensorReading() {
        assertTrue(repository.validateSensorReading(0, 0f))
        assertTrue(repository.validateSensorReading(50, 50.5f))
        assertTrue(repository.validateSensorReading(100, 100f))
        
        assertFalse(repository.validateSensorReading(-1, 50f))
        assertFalse(repository.validateSensorReading(101, 50f))
        assertFalse(repository.validateSensorReading(50, -0.1f))
        assertFalse(repository.validateSensorReading(50, 100.1f))
    }

    @Test
    fun testValidateScheduleTime() {
        assertTrue(repository.validateScheduleTime(0, 0))
        assertTrue(repository.validateScheduleTime(12, 30))
        assertTrue(repository.validateScheduleTime(23, 59))
        
        assertFalse(repository.validateScheduleTime(-1, 30))
        assertFalse(repository.validateScheduleTime(24, 30))
        assertFalse(repository.validateScheduleTime(12, -1))
        assertFalse(repository.validateScheduleTime(12, 60))
    }

    @Test
    fun testValidateThresholds() {
        assertTrue(repository.validateThresholds(40, 45))
        assertTrue(repository.validateThresholds(10, 90))
        
        assertFalse(repository.validateThresholds(9, 45))
        assertFalse(repository.validateThresholds(40, 91))
        assertFalse(repository.validateThresholds(45, 40)) // ON >= OFF is invalid
        assertFalse(repository.validateThresholds(40, 40)) // ON == OFF is invalid
    }
}
