package com.example.keeper.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class Patient(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val age: Int,
    val gender: String,
    val phone: String,
    val email: String,
    val visitDate: String,
    val paymentMethod: String
)
