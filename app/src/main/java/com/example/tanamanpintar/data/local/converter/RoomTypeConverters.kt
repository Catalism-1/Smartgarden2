package com.example.tanamanpintar.data.local.converter

import androidx.room.TypeConverter
import com.example.tanamanpintar.data.local.entity.GardenMode
import com.example.tanamanpintar.data.local.entity.PumpState
import com.example.tanamanpintar.data.local.entity.WateringTriggerType
import com.example.tanamanpintar.data.local.entity.WateringAction

class RoomTypeConverters {
    @TypeConverter
    fun fromGardenMode(mode: GardenMode): String = mode.name

    @TypeConverter
    fun toGardenMode(value: String): GardenMode = GardenMode.valueOf(value)

    @TypeConverter
    fun fromPumpState(state: PumpState): String = state.name

    @TypeConverter
    fun toPumpState(value: String): PumpState = PumpState.valueOf(value)

    @TypeConverter
    fun fromWateringTriggerType(trigger: WateringTriggerType): String = trigger.name

    @TypeConverter
    fun toWateringTriggerType(value: String): WateringTriggerType = WateringTriggerType.valueOf(value)

    @TypeConverter
    fun fromWateringAction(action: WateringAction): String = action.name

    @TypeConverter
    fun toWateringAction(value: String): WateringAction = WateringAction.valueOf(value)
}
