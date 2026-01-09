package com.example.programmingherotask.model

import androidx.room.TypeConverter
import kotlinx.serialization.json.Json

class StringListConverter {
    @TypeConverter
    fun fromList(value: List<String>): String {
        return Json.Default.encodeToString(value)
    }

    @TypeConverter
    fun toList(value: String): List<String> {
        return Json.Default.decodeFromString(value)
    }
}