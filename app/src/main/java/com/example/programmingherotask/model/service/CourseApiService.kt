package com.example.programmingherotask.model.service

import com.example.programmingherotask.model.remote.data.CourseDto
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.request.*

class CourseApiService (private val client: HttpClient){
    suspend fun getCourses(): List<CourseDto> {
        return try {
            client.get("https://programminghero.free.beeceptor.com/").body()
        } catch (e: Exception) {
            emptyList()
        }
    }
}