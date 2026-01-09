package com.example.programmingherotask.model.remote.repository

import com.example.programmingherotask.model.remote.Course
import com.example.programmingherotask.model.remote.toDomain
import com.example.programmingherotask.model.remote.toEntity
import com.example.programmingherotask.model.room.CourseDao
import com.example.programmingherotask.model.service.CourseApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CourseRepository @Inject constructor(
    private val apiService: CourseApiService,
    private  val courseDao: CourseDao
) {
    fun getAllCourses(): Flow<List<Course>>{
        return courseDao.getAllCourses().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    fun searchCourses(query: String): Flow<List<Course>> {
        return courseDao.searchCourses(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    fun getCourseById(id: String): Flow<Course?> {
        return courseDao.getCourseById(id).map { it?.toDomain() }
    }

    suspend fun syncCourses() {
        try {
            val remoteCourses = apiService.getCourses()
            val entities = remoteCourses.map { it.toEntity() }
            courseDao.insertCourses(entities)
        } catch (e: Exception) {
        }
    }

    suspend fun markAsEnrolled(course: Course) {
        val updatedCourse = course.copy(isEnrolled = true)
        courseDao.updateCourse(updatedCourse.toEntity())
    }
}