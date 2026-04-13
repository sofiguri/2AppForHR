package com.example.appforhr.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import java.time.LocalDate
import com.example.appforhr.data.enums.WorkDayType
import androidx.room.Index

@Entity(
    tableName = "work_time",
    foreignKeys = [
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["id"],
            childColumns = ["employeeId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("employeeId")]
)

data class WorkTimeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val employeeId: Int,

    val date: LocalDate,

    val hours: Int,

    val type: WorkDayType
)
