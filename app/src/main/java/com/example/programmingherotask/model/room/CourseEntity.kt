package com.example.programmingherotask.model.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.programmingherotask.model.StringListConverter

@Entity(tableName = "courses")
@TypeConverters(StringListConverter::class)
data class CourseEntity(
    @PrimaryKey val courseId: String,
    val title: String,
    val descriptionShort: String,
    val instructorName: String,
    val instructorExpertise: String,
    val durationWeeks: Int,
    val priceUsd: Double,
    val isPremium: Boolean,
    val tags: List<String>,
    val rating: Double,
    val isEnrolled: Boolean = false
)
