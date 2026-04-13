package com.example.appforhr.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.appforhr.data.entity.UserEntity

@Dao
interface UserDao {

    @Insert
    suspend fun insert(user: UserEntity)

    @Query("SELECT * FROM users WHERE login = :login LIMIT 1")
    suspend fun getByLogin(login: String): UserEntity?
    @Query("SELECT * FROM users WHERE login = :login AND password = :password LIMIT 1")
    suspend fun login(login: String, password: String): UserEntity?
}