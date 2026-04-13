package com.example.appforhr.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.appforhr.data.dao.EmployeeDao
import com.example.appforhr.data.dao.WorkTimeDao
import com.example.appforhr.data.entity.EmployeeEntity
import com.example.appforhr.data.entity.WorkTimeEntity
import com.example.appforhr.data.converters.Converters
import com.example.appforhr.data.converters.LocalDateConverter
import com.example.appforhr.data.converters.WorkDayTypeConverter
import com.example.appforhr.data.entity.UserEntity
import com.example.appforhr.data.dao.UserDao
import com.example.appforhr.data.dao.VacationDao
import com.example.appforhr.data.entity.Vacation
import com.example.appforhr.data.entity.TrainingEntity
import com.example.appforhr.data.dao.TrainingDao
@Database(
    entities = [
        EmployeeEntity::class,
        WorkTimeEntity::class,
        UserEntity::class,
        Vacation::class,
        TrainingEntity::class
    ],
    version = 7,
    exportSchema = false
)
@TypeConverters(
    Converters::class,
    LocalDateConverter::class,
    WorkDayTypeConverter::class
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun employeeDao(): EmployeeDao
    abstract fun workTimeDao(): WorkTimeDao

    abstract fun trainingDao(): TrainingDao
    abstract fun vacationDao(): VacationDao
    abstract fun userDao(): UserDao
    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}