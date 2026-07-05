package com.example.tanamanpintar.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plants")
data class PlantEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val condition: String,
    val imageUri: String?,
    val isActive: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)
