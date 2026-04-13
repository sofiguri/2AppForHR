package com.example.appforhr.data.dao

import androidx.room.*
import com.example.appforhr.data.entity.WorkTimeEntity
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate
@Dao
interface WorkTimeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(workTime: WorkTimeEntity)

    @Query("SELECT * FROM work_time WHERE employeeId = :employeeId ORDER BY date DESC")
    fun getWorkTimeForEmployee(employeeId: Int): Flow<List<WorkTimeEntity>>

    @Query("SELECT SUM(hours) FROM work_time WHERE employeeId = :employeeId")
    suspend fun getTotalHours(employeeId: Int): Int?

    @Query("SELECT * FROM work_time WHERE employeeId = :employeeId AND date = :date LIMIT 1")
    suspend fun getWorkDay(employeeId: Int, date: LocalDate): WorkTimeEntity?

    @Update
    suspend fun update(entity: WorkTimeEntity)

    @Query("""
        SELECT SUM(hours) FROM work_time 
        WHERE employeeId = :employeeId 
        AND strftime('%m', date) = :month 
        AND strftime('%Y', date) = :year
    """)
    suspend fun getTotalHoursForMonth(
        employeeId: Int,
        month: String,
        year: String
    ): Int?
}