package com.example.convertisseurdevise.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "devises")
data class Devise(
    @PrimaryKey
    val code: String,
    val designation: String,
    val nombre: Int,
    val drapeau: String
)
