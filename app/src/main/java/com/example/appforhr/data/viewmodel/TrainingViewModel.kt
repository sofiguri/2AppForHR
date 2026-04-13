package com.example.appforhr.data.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.appforhr.data.database.AppDatabase
import java.time.LocalDate
import kotlinx.coroutines.launch
import com.example.appforhr.data.entity.TrainingEntity
import kotlinx.coroutines.flow.Flow
class TrainingViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).trainingDao()
    fun getTrainings(employeeId: Int): Flow<List<TrainingEntity>> {
        return dao.getTrainings(employeeId)
    }
    fun addTraining(
        employeeId: Int,
        startDate: LocalDate,
        endDate: LocalDate,
        place: String,
        city: String,
        specialty: String
    ) {
        viewModelScope.launch {
            dao.insert(
                TrainingEntity(
                    employeeId = employeeId,
                    startDate = startDate,
                    endDate = endDate,
                    place = place,
                    city = city,
                    specialty = specialty
                )
            )
        }
    }
}