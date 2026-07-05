package com.example.tanamanpintar.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "watering_events",
    foreignKeys = [
        ForeignKey(
            entity = PlantEntity::class,
            parentColumns = ["id"],
            childColumns = ["plantId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = DeviceEntity::class,
            parentColumns = ["id"],
            childColumns = ["deviceId"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index(value = ["plantId", "createdAt"]),
        Index(value = ["deviceId"])
    ]
)
data class WateringEventEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val plantId: Long,
    val deviceId: Long?,
    val triggerType: WateringTriggerType,
    val action: WateringAction,
    val soilMoistureAtEvent: Int?,
    val durationSeconds: Int?,
    val createdAt: Long,
    val note: String?
)
