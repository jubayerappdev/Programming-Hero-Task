package com.example.programmingherotask.model.remote

data class Course(
    val courseId: String,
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