package com.example.appforhr.data.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.appforhr.data.database.AppDatabase
import com.example.appforhr.data.entity.Vacation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate

class VacationViewModel(application: Application) : AndroidViewModel(application) {

    private val vacationDao = AppDatabase.getDatabase(application).vacationDao()

    private val _vacations = MutableStateFlow<List<Vacation>>(emptyList())
    val vacations: StateFlow<List<Vacation>> = _vacations

    init {
        loadVacations()
    }

    private fun loadVacations() {
        viewModelScope.launch {
            _vacations.value = vacationDao.getAll()
        }
    }

    fun insertVacation(vacation: Vacation) {
        viewModelScope.launch {
            vacationDao.insert(vacation)
            loadVacations()
        }
    }

    fun deleteVacation(vacation: Vacation) {
        viewModelScope.launch {
            vacationDao.delete(vacation)
            loadVacations()
        }
    }

    // Удаление отпуска по диапазону для сотрудника
    fun deleteVacationsForEmployeeInRange(employeeId: Int, start: LocalDate, end: LocalDate) {
        viewModelScope.launch {
            val toDelete = _vacations.value.filter { v ->
                v.employeeId == employeeId &&
                        LocalDate.parse(v.startDate) <= end &&
                        LocalDate.parse(v.endDate) >= start
            }
            toDelete.forEach { vacationDao.delete(it) }
            loadVacations()
        }
    }
}