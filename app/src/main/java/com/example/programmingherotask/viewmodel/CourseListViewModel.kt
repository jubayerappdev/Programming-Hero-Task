package com.example.programmingherotask.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.programmingherotask.model.remote.Course
import com.example.programmingherotask.model.remote.repository.CourseRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CourseListViewModel @Inject constructor(
    private val repository: CourseRepository
) : ViewModel(){
    private val _searchQuery = MutableStateFlow("")
    val searchQuery : StateFlow<String> = _searchQuery.asStateFlow()

    val courses: StateFlow<List<Course>> = _searchQuery
        .flatMapLatest { query->
            if (query.isBlank()) {
                repository.getAllCourses()
            } else {
                repository.searchCourses(query)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        syncCourses()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    private fun syncCourses() {
        viewModelScope.launch {
            repository.syncCourses()
        }
    }
}

