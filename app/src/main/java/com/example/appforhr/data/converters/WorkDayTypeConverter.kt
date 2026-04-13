package com.example.appforhr.data.converters

import androidx.room.TypeConverter
import com.example.appforhr.data.enums.WorkDayType

class WorkDayTypeConverter {

    @TypeConverter
    fun fromType(type: WorkDayType): String {
        return type.name
    }

    @TypeConverter
    fun toType(value: String): WorkDayType {
        return WorkDayType.valueOf(value)
    }
}