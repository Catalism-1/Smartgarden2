package com.example.tanamanpintar.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "devices",
    foreignKeys = [
        ForeignKey(
            entity = PlantEntity::class,
            parentColumns = ["id"],
            childColumns = ["plantId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["plantId"], unique = true)
    ]
)
data class DeviceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val plantId: Long,
    val deviceName: String,
    val deviceType: String,
    val isOnline: Boolean,
    val mode: GardenMode,
    val pumpState: PumpState,
    val lastSeenAt: Long?,
    val updatedAt: Long
)
