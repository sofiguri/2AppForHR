package com.example.appforhr.data.entity
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import androidx.room.ForeignKey
import androidx.room.Index
@Entity(
    tableName = "training",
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
data class TrainingEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val employeeId: Int,

    val startDate: LocalDate,
    val endDate: LocalDate,

    val place: String,
    val city: String,
    val specialty: String
)