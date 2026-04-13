package com.example.appforhr.data.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.appforhr.data.database.AppDatabase
import com.example.appforhr.data.entity.UserEntity

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val userDao = AppDatabase.getDatabase(application).userDao()

    suspend fun register(login: String, password: String): String? {

        val existing = userDao.getByLogin(login)
        if (existing != null) {
            return "Пользователь уже существует"
        }

        userDao.insert(UserEntity(login = login, password = password))
        return null
    }

    suspend fun login(login: String, password: String): Boolean {
        return userDao.login(login, password) != null
    }
}