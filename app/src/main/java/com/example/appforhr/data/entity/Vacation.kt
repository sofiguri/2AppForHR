package com.example.appforhr.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vacations")
data class Vacation(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val employeeId: Int,

    val startDate: String,

    val endDate: String
)