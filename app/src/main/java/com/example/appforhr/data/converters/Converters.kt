package com.example.appforhr.data.converters

import androidx.room.TypeConverter
import java.time.LocalDate
import com.example.appforhr.data.enums.*

class Converters {
    @TypeConverter
    fun fromGender(gender: Gender): String {
        return gender.name
    }

    @TypeConverter
    fun toGender(value: String): Gender {
        return Gender.valueOf(value)
    }
}
