package com.example.programmingherotask.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.programmingherotask.model.remote.Course
import com.example.programmingherotask.model.remote.repository.CourseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CourseDetailViewModel @Inject constructor(
    private val repository: CourseRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val courseId: String = savedStateHandle.get<String>("courseId") ?: ""

    val course: StateFlow<Course?> = repository.getCourseById(courseId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun markAsEnrolled() {
        viewModelScope.launch {
            course.value?.let {
                repository.markAsEnrolled(it)
            }
        }
    }
}//