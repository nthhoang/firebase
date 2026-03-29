package com.example.firebase.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firebase.data.model.Course
import com.example.firebase.data.repository.CourseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CourseViewModel(
    private val repository: CourseRepository = CourseRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(CourseUiState())
    val uiState: StateFlow<CourseUiState> = _uiState.asStateFlow()

    init {
        loadCourses()
    }

    fun loadCourses() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, message = null)
            try {
                val courseList = repository.getAllCourses()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    courses = courseList
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Lỗi tải dữ liệu"
                )
            }
        }
    }

    fun addCourse(
        courseName: String,
        courseDuration: String,
        courseDescription: String,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, message = null)
            try {
                repository.addCourse(courseName, courseDuration, courseDescription)
                val courseList = repository.getAllCourses()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    courses = courseList,
                    message = "Thêm khóa học thành công"
                )
                onSuccess()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Lỗi thêm khóa học"
                )
            }
        }
    }

    fun getCourseById(courseID: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, message = null)
            try {
                val course = repository.getCourseById(courseID)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    selectedCourse = course
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Lỗi lấy chi tiết khóa học"
                )
            }
        }
    }

    fun updateCourse(
        courseID: String,
        courseName: String,
        courseDuration: String,
        courseDescription: String,
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, message = null)
            try {
                val updatedCourse = Course(
                    courseID = courseID,
                    courseName = courseName.trim(),
                    courseDuration = courseDuration.trim(),
                    courseDescription = courseDescription.trim()
                )
                repository.updateCourse(updatedCourse)
                val courseList = repository.getAllCourses()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    courses = courseList,
                    selectedCourse = updatedCourse,
                    message = "Cập nhật thành công"
                )
                onSuccess()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Lỗi cập nhật khóa học"
                )
            }
        }
    }

    fun deleteCourse(courseID: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, message = null)
            try {
                repository.deleteCourse(courseID)
                val courseList = repository.getAllCourses()
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    courses = courseList,
                    message = "Xóa thành công"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Lỗi xóa khóa học"
                )
            }
        }
    }

    fun clearMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }

    fun clearSelectedCourse() {
        _uiState.value = _uiState.value.copy(selectedCourse = null)
    }
}