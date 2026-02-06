package com.example.convertisseurdevise.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cours_devises")
data class CoursDevise(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val codeDevise: String,
    val coursParRapportTND: Double,
    val date: Long,
    val variation: Double = 0.0
)
