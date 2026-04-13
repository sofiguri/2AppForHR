package com.example.appforhr.data.entity


import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate
import com.example.appforhr.data.enums.*

@Entity(tableName = "employees")
data class EmployeeEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val lastName: String,
    val firstName: String,
    val middleName: String,

    val gender: Gender,
    val birthDate: LocalDate,

    val snils: String,
    val inn: String,

    val passportSeries: String,
    val passportNumber: String,
    val passportIssueDate: LocalDate,
    val passportIssuedBy: String,

    val address: String,
    val phone: String,
    val email: String,

    val positionCategory: PositionCategory,
    val positionGroup: PositionGroup,
    val positionName: String,
    val department: String,

    val serviceStartDate: LocalDate,
    val appointmentDate: LocalDate,
    val classRank: String,
    val classRankDate: LocalDate,

    val contractType: ContractType,
    val contractStart: LocalDate,
    val contractEnd: LocalDate?,

    val workSchedule: String,
    val status: EmployeeStatus,

    val educationLevel: String,
    val university: String,
    val specialty: String,
    val graduationYear: Int,

    val additionalEducation: Boolean,
    val lastTrainingDate: LocalDate?,

    val hasSecurityAccess: Boolean,
    val accessLevel: String?,
    val lastAttestationDate: LocalDate?,
    val attestationResult: String?,
    val photoUri: String? = null
)
