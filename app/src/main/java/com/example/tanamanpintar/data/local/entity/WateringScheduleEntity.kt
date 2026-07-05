package com.example.tanamanpintar.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "watering_schedules",
    foreignKeys = [
        ForeignKey(
            entity = PlantEntity::class,
            parentColumns = ["id"],
            childColumns = ["plantId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["plantId"])
    ]
)
data class WateringScheduleEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val plantId: Long,
    val hour: Int,
    val minute: Int,
    val enabled: Boolean,
    val moistureThresholdOn: Int = 40,
    val moistureThresholdOff: Int = 45,
    val createdAt: Long,
    val updatedAt: Long
)
