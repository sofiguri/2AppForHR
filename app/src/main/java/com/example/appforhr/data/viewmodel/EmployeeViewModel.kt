package com.example.appforhr.data.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.appforhr.data.database.AppDatabase
import com.example.appforhr.data.entity.EmployeeEntity
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import com.example.appforhr.data.enums.EmployeeStatus
class EmployeeViewModel(application: Application) : AndroidViewModel(application) {

    private val employeeDao = AppDatabase.getDatabase(application).employeeDao()

    // 🔥 Подписка на Flow из Room
    val employees: StateFlow<List<EmployeeEntity>> =
        employeeDao.getAll()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
    val activeEmployees =
        employeeDao.getActiveEmployees()
            .stateIn(
                viewModelScope,
                kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    val firedEmployees =
        employeeDao.getFiredEmployees()
            .stateIn(
                viewModelScope,
                kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5000),
                emptyList()
            )
    fun insertEmployee(employee: EmployeeEntity) {
        viewModelScope.launch {
            employeeDao.insert(employee)
        }
    }

    fun updateEmployee(employee: EmployeeEntity) {
        viewModelScope.launch {
            employeeDao.updateEmployee(employee)
        }
    }

    suspend fun getEmployeeById(id: Int): EmployeeEntity? {
        return employeeDao.getEmployeeById(id)
    }

    fun deleteEmployee(employee: EmployeeEntity) {
        viewModelScope.launch {
            employeeDao.deleteEmployee(employee)
        }
    }

    fun deleteEmployeeById(id: Int) {
        viewModelScope.launch {
            employeeDao.deleteById(id)
        }
    }

    fun searchEmployees(query: String) {
        viewModelScope.launch {
            val result =
                if (query.isBlank())
                    employeeDao.getAll().first()
                else
                    employeeDao.searchEmployees(query)

            _searchResult.value = result
        }
    }

    private val _searchResult = MutableStateFlow<List<EmployeeEntity>>(emptyList())
    val searchResult: StateFlow<List<EmployeeEntity>> = _searchResult

    fun sortByLastName() {
        viewModelScope.launch {
            _searchResult.value = employeeDao.sortByLastName()
        }
    }
    fun getEmployeeFlow(id: Int): Flow<EmployeeEntity?> {
        return employeeDao.getEmployeeFlow(id)
    }
    fun sortByStartDate() {
        viewModelScope.launch {
            _searchResult.value = employeeDao.sortByStartDate()
        }
    }
    fun fireEmployee(employee: EmployeeEntity) {

        viewModelScope.launch {

            val firedEmployee = employee.copy(
                status = com.example.appforhr.data.enums.EmployeeStatus.FIRED
            )

            employeeDao.updateEmployee(firedEmployee)
        }
    }
    fun restoreEmployee(employee: EmployeeEntity) {

        viewModelScope.launch {

            val restored = employee.copy(
                status = EmployeeStatus.ACTIVE
            )

            employeeDao.updateEmployee(restored)
        }
    }
    fun sortByStatus() {
        viewModelScope.launch {
            _searchResult.value = employeeDao.sortByStatus()
        }
    }
}