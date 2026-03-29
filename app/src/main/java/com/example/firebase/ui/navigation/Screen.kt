package com.example.firebase.ui.navigation

sealed class Screen(val route: String) {
    data object AddCourse : Screen("add_course")
    data object CourseList : Screen("course_list")
    data object UpdateCourse : Screen("update_course/{courseId}") {
        fun createRoute(courseId: String): String = "update_course/$courseId"
    }
}