package com.example.programmingherotask.model.remote

import com.example.programmingherotask.model.remote.data.CourseDto
import com.example.programmingherotask.model.room.CourseEntity



fun CourseDto.toEntity(): CourseEntity {
    return CourseEntity(
        courseId = courseId,
        title = title,
        descriptionShort = descriptionShort,
        instructorName = instructor.name,
        instructorExpertise = instructor.expertiseLevel,
        durationWeeks = durationWeeks,
        priceUsd = priceUsd,
        isPremium = isPremium,
        tags = tags,
        rating = rating
    )
}

fun CourseEntity.toDomain(): Course {
    return Course(
        courseId = courseId,
        title = title,
        descriptionShort = descriptionShort,
        instructorName = instructorName,
        instructorExpertise = instructorExpertise,
        durationWeeks = durationWeeks,
        priceUsd = priceUsd,
        isPremium = isPremium,
        tags = tags,
        rating = rating,
        isEnrolled = isEnrolled
    )
}

fun Course.toEntity(): CourseEntity {
    return CourseEntity(
        courseId = courseId,
        title = title,
        descriptionShort = descriptionShort,
        instructorName = instructorName,
        instructorExpertise = instructorExpertise,
        durationWeeks = durationWeeks,
        priceUsd = priceUsd,
        isPremium = isPremium,
        tags = tags,
        rating = rating,
        isEnrolled = isEnrolled
    )
}