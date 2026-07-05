package com.example.tanamanpintar.data.repository

import com.example.tanamanpintar.data.local.SmartGardenDatabase
import com.example.tanamanpintar.data.local.entity.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class SmartGardenRepository(private val database: SmartGardenDatabase) {

    private val plantDao by lazy { database.plantDao() }
    private val sensorLogDao by lazy { database.sensorLogDao() }
    private val deviceDao by lazy { database.deviceDao() }
    private val wateringScheduleDao by lazy { database.wateringScheduleDao() }
    private val wateringEventDao by lazy { database.wateringEventDao() }
    private val careScheduleDao by lazy { database.careScheduleDao() }

    // 1. Validation Rules
    fun validateSensorReading(soilMoisture: Int, airHumidity: Float): Boolean {
        return soilMoisture in 0..100 && airHumidity in 0f..100f
    }

    fun validateScheduleTime(hour: Int, minute: Int): Boolean {
        return hour in 0..23 && minute in 0..59
    }

    fun validateThresholds(thresholdOn: Int, thresholdOff: Int): Boolean {
        return thresholdOn in 10..90 && thresholdOff in 10..90 && thresholdOn < thresholdOff
    }

    // 2. Default Initialization
    suspend fun createDefaultGardenIfNeeded() = withContext(Dispatchers.IO) {
        val activePlant = plantDao.getActivePlant()
        if (activePlant == null) {
            val now = System.currentTimeMillis()
            
            // Create default PlantEntity
            val plant = PlantEntity(
                name = "SmartGarden",
                condition = "Aktif",
                imageUri = null,
                isActive = true,
                createdAt = now,
                updatedAt = now
            )
            val plantId = plantDao.insertPlant(plant)

            // Create default DeviceEntity
            val device = DeviceEntity(
                plantId = plantId,
                deviceName = "ESP32-Garden",
                deviceType = "ESP32",
                isOnline = false,
                mode = GardenMode.AUTO,
                pumpState = PumpState.OFF,
                lastSeenAt = null,
                updatedAt = now
            )
            val deviceId = deviceDao.insertDevice(device)

            // Create default WateringScheduleEntity (8:00 AM, AUTO threshold ON: 40, OFF: 45)
            val wateringSchedule = WateringScheduleEntity(
                plantId = plantId,
                hour = 8,
                minute = 0,
                enabled = true,
                moistureThresholdOn = 40,
                moistureThresholdOff = 45,
                createdAt = now,
                updatedAt = now
            )
            wateringScheduleDao.insertSchedule(wateringSchedule)

            // Create default CareScheduleEntity (DatePicker UI default)
            val careSchedule = CareScheduleEntity(
                plantId = plantId,
                careType = "Pemupukan Organik",
                scheduleDate = now + (24 * 60 * 60 * 1000), // Besok
                isCompleted = false,
                createdAt = now
            )
            careScheduleDao.insertCareSchedule(careSchedule)
        }
    }

    // 3. Sensor Readings
    suspend fun saveSensorReading(
        plantId: Long,
        soilMoisture: Int,
        temperature: Float,
        airHumidity: Float
    ): Long = withContext(Dispatchers.IO) {
        if (!validateSensorReading(soilMoisture, airHumidity)) {
            throw IllegalArgumentException("Invalid sensor reading: soilMoisture=$soilMoisture (0..100), airHumidity=$airHumidity (0..100)")
        }
        val log = SensorLogEntity(
            plantId = plantId,
            soilMoisture = soilMoisture,
            temperature = temperature,
            airHumidity = airHumidity,
            recordedAt = System.currentTimeMillis()
        )
        sensorLogDao.insertSensorLog(log)
    }

    // 4. Device State Management
    suspend fun updateDeviceState(
        deviceId: Long,
        pumpState: PumpState,
        mode: GardenMode,
        isOnline: Boolean
    ) = withContext(Dispatchers.IO) {
        val now = System.currentTimeMillis()
        // First get the device to update it properly
        // Note: we can use direct queries in deviceDao
        deviceDao.updatePumpState(deviceId, pumpState, now)
        deviceDao.updateMode(deviceId, mode, now)
        deviceDao.updateConnectionStatus(deviceId, isOnline, now, now)
    }

    // 5. Schedule Management
    suspend fun saveSchedule(schedule: WateringScheduleEntity): Long = withContext(Dispatchers.IO) {
        if (!validateScheduleTime(schedule.hour, schedule.minute)) {
            throw IllegalArgumentException("Invalid schedule time: hour=${schedule.hour} (0..23), minute=${schedule.minute} (0..59)")
        }
        if (!validateThresholds(schedule.moistureThresholdOn, schedule.moistureThresholdOff)) {
            throw IllegalArgumentException("Invalid thresholds: ON=${schedule.moistureThresholdOn}, OFF=${schedule.moistureThresholdOff} (10..90 and ON < OFF)")
        }
        
        if (schedule.id == 0L) {
            wateringScheduleDao.insertSchedule(schedule)
        } else {
            wateringScheduleDao.updateSchedule(schedule)
            schedule.id
        }
    }

    // 6. Care Schedule Management (DatePicker Kalender)
    suspend fun saveCareSchedule(schedule: CareScheduleEntity): Long = withContext(Dispatchers.IO) {
        if (schedule.id == 0L) {
            careScheduleDao.insertCareSchedule(schedule)
        } else {
            careScheduleDao.updateCareSchedule(schedule)
            schedule.id
        }
    }

    // 7. Watering Event / History Management
    suspend fun recordWateringEvent(event: WateringEventEntity): Long = withContext(Dispatchers.IO) {
        // Soil moisture at event validation if provided
        event.soilMoistureAtEvent?.let {
            if (it !in 0..100) {
                throw IllegalArgumentException("Invalid soil moisture at event: $it (0..100)")
            }
        }
        wateringEventDao.insertWateringEvent(event)
    }

    // 8. Observers (Reactive flows for UI)
    fun observeActivePlant(): Flow<PlantEntity?> = plantDao.getActivePlantFlow()

    fun observeDeviceByPlant(plantId: Long): Flow<DeviceEntity?> = deviceDao.getDeviceByPlantFlow(plantId)

    fun observeLatestSensorLog(plantId: Long): Flow<SensorLogEntity?> = sensorLogDao.getLatestSensorLogFlow(plantId)

    fun observeSchedules(plantId: Long): Flow<List<WateringScheduleEntity>> = wateringScheduleDao.getScheduleByPlantFlow(plantId)

    fun observeCareSchedules(plantId: Long): Flow<List<CareScheduleEntity>> = careScheduleDao.getCareSchedulesByPlantFlow(plantId)

    fun observeLatestCareSchedule(plantId: Long): Flow<CareScheduleEntity?> = careScheduleDao.getLatestCareScheduleFlow(plantId)

    fun observeSensorHistory(plantId: Long, limit: Int): Flow<List<SensorLogEntity>> = sensorLogDao.getSensorLogsByPlantFlow(plantId, limit)

    fun observeWateringHistory(plantId: Long, limit: Int): Flow<List<WateringEventEntity>> = wateringEventDao.getRecentEventsByPlantFlow(plantId, limit)
}
