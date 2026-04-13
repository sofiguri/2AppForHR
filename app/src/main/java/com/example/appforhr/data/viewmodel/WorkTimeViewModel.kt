package com.example.appforhr.data.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.appforhr.data.database.AppDatabase
import com.example.appforhr.data.entity.WorkTimeEntity
import com.example.appforhr.data.enums.WorkDayType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.time.LocalDate

class WorkTimeViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).workTimeDao()

    fun addWorkDay(employeeId: Int, date: LocalDate, hours: Int) {
        viewModelScope.launch {
            dao.insert(
                WorkTimeEntity(
                    employeeId = employeeId,
                    date = date,
                    hours = hours,
                    type = WorkDayType.WORK
                )
            )
        }
    }

    fun addHours(employeeId: Int, date: LocalDate, hours: Int) {
        viewModelScope.launch {

            val existing = dao.getWorkDay(employeeId, date)

            if (existing == null) {
                dao.insert(
                    WorkTimeEntity(
                        employeeId = employeeId,
                        date = date,
                        hours = hours,
                        type = WorkDayType.WORK
                    )
                )
            } else {
                dao.update(
                    existing.copy(
                        hours = existing.hours + hours
                    )
                )
            }
        }
    }

    suspend fun getHoursForDate(employeeId: Int, date: LocalDate): Int {
        return dao.getWorkDay(employeeId, date)?.hours ?: 0
    }

    suspend fun getTotalHours(employeeId: Int): Int {
        return dao.getTotalHours(employeeId) ?: 0
    }

    suspend fun getTotalHoursForMonth(
        employeeId: Int,
        month: Int,
        year: Int
    ): Int {
        val monthStr = String.format("%02d", month)
        return dao.getTotalHoursForMonth(employeeId, monthStr, year.toString()) ?: 0
    }

    fun getWorkTime(employeeId: Int): Flow<List<WorkTimeEntity>> {
        return dao.getWorkTimeForEmployee(employeeId)
    }
}