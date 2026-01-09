package com.example.programmingherotask.model.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.programmingherotask.model.StringListConverter

@Database(entities = [CourseEntity::class], version = 1, exportSchema = false)
@TypeConverters(StringListConverter::class)
abstract class CourseDatabase : RoomDatabase(){
    abstract fun courseDao(): CourseDao
}