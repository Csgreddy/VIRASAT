package com.example.virasat.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "heritage_sites")
data class HeritageSite(
    @PrimaryKey val id: String,
    val nameEn: String,
    val nameKn: String,
    val descriptionEn: String,
    val descriptionKn: String,
    val latitude: Double,
    val longitude: Double,
    val audioFileName: String, // Name of raw resource
    val hiddenFactEn: String,
    val hiddenFactKn: String,
    val qrCodeId: String,
    val category: String, // "Temple", "Fort", "Waterfall", "Museum", "Other"
    val imageUrl: String,
    val famousFoodEn: String = "",
    val famousFoodKn: String = "",
    val isVisited: Boolean = false
)
