package com.example.firebase.viewmodel

import com.example.firebase.data.model.Course

data class CourseUiState(
    val isLoading: Boolean = false,
    val courses: List<Course> = emptyList(),
    val selectedCourse: Course? = null,
    val message: String? = null
)