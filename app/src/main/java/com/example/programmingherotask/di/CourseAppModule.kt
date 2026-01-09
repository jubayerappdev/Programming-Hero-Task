package com.example.programmingherotask.di

import android.content.Context
import androidx.room.Room
import com.example.programmingherotask.model.room.CourseDao
import com.example.programmingherotask.model.room.CourseDatabase
import com.example.programmingherotask.model.service.CourseApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import io.ktor.client.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.plugins.logging.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CourseAppModule {

    @Provides
    @Singleton
    fun provideKtorClient(): HttpClient {
        return HttpClient(Android) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                })
            }
            install(Logging) {
                level = LogLevel.INFO
            }
        }
    }

    @Provides
    @Singleton
    fun provideCourseApiService(client: HttpClient): CourseApiService {
        return CourseApiService(client)
    }

    @Provides
    @Singleton
    fun provideCourseDatabase(@ApplicationContext context: Context): CourseDatabase {
        return Room.databaseBuilder(
            context,
            CourseDatabase::class.java,
            "course_database"
        ).build()
    }

    @Provides
    fun provideCourseDao(database: CourseDatabase): CourseDao {
        return database.courseDao()
    }
}