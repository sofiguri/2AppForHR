package com.example.appforhr.data.dao

import androidx.room.*
import com.example.appforhr.data.entity.Vacation

@Dao
interface VacationDao {

    @Insert
    suspend fun insert(vacation: Vacation)

    @Delete
    suspend fun delete(vacation: Vacation)

    @Query("SELECT * FROM vacations")
    suspend fun getAll(): List<Vacation>

    @Query("DELETE FROM vacations WHERE id = :id")
    suspend fun deleteById(id: Int)
}