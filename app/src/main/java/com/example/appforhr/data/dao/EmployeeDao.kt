package com.example.appforhr.data.dao

import androidx.room.*
import com.example.appforhr.data.entity.EmployeeEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {

    @Insert
    suspend fun insert(employee: EmployeeEntity)

    @Update
    suspend fun updateEmployee(employee: EmployeeEntity)

    @Delete
    suspend fun deleteEmployee(employee: EmployeeEntity)

    @Query("DELETE FROM employees WHERE id = :id")
    suspend fun deleteById(id: Int)

    // 🔥 Главное — Flow
    @Query("SELECT * FROM employees ORDER BY lastName")
    fun getAll(): Flow<List<EmployeeEntity>>

    @Query("SELECT * FROM employees WHERE id = :id")
    suspend fun getEmployeeById(id: Int): EmployeeEntity?

    @Query("""
        SELECT * FROM employees 
        WHERE lastName LIKE '%' || :query || '%'
        OR firstName LIKE '%' || :query || '%'
        OR middleName LIKE '%' || :query || '%'
        ORDER BY lastName ASC
    """)
    suspend fun searchEmployees(query: String): List<EmployeeEntity>

    @Query("SELECT * FROM employees ORDER BY lastName ASC")
    suspend fun sortByLastName(): List<EmployeeEntity>

    @Query("SELECT * FROM employees ORDER BY serviceStartDate DESC")
    suspend fun sortByStartDate(): List<EmployeeEntity>

    @Query("SELECT * FROM employees WHERE status != 'FIRED' ORDER BY lastName")
    fun getActiveEmployees(): kotlinx.coroutines.flow.Flow<List<EmployeeEntity>>
    @Query("SELECT * FROM employees WHERE id = :id")
    fun getEmployeeFlow(id: Int): Flow<EmployeeEntity?>
    @Query("SELECT * FROM employees WHERE status = 'FIRED' ORDER BY lastName")
    fun getFiredEmployees(): kotlinx.coroutines.flow.Flow<List<EmployeeEntity>>
    @Query("SELECT * FROM employees ORDER BY status ASC")
    suspend fun sortByStatus(): List<EmployeeEntity>

}