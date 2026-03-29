package com.example.firebase.ui.navigation

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.firebase.ui.screen.add.AddCourseScreen
import com.example.firebase.ui.screen.list.CourseListScreen
import com.example.firebase.ui.screen.update.UpdateCourseScreen
import com.example.firebase.viewmodel.CourseViewModel

@Composable
fun AppNavGraph(
    courseViewModel: CourseViewModel = viewModel()
) {
    val navController = rememberNavController()
    val uiState by courseViewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(uiState.message) {
        uiState.message?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
            courseViewModel.clearMessage()
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.AddCourse.route
    ) {
        composable(Screen.AddCourse.route) {
            AddCourseScreen(
                uiState = uiState,
                onAddCourse = { name, duration, description, onDone ->
                    courseViewModel.addCourse(name, duration, description, onDone)
                },
                onNavigateToList = {
                    navController.navigate(Screen.CourseList.route)
                }
            )
        }

        composable(Screen.CourseList.route) {
            CourseListScreen(
                uiState = uiState,
                onRefresh = { courseViewModel.loadCourses() },
                onUpdateClick = { courseId ->
                    navController.navigate(Screen.UpdateCourse.createRoute(courseId))
                },
                onDeleteClick = { courseId ->
                    courseViewModel.deleteCourse(courseId)
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.UpdateCourse.route,
            arguments = listOf(
                navArgument("courseId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val courseId = backStackEntry.arguments?.getString("courseId").orEmpty()

            LaunchedEffect(courseId) {
                courseViewModel.getCourseById(courseId)
            }

            UpdateCourseScreen(
                uiState = uiState,
                onUpdateCourse = { name, duration, description, onDone ->
                    courseViewModel.updateCourse(
                        courseID = courseId,
                        courseName = name,
                        courseDuration = duration,
                        courseDescription = description,
                        onSuccess = onDone
                    )
                },
                onBack = {
                    courseViewModel.clearSelectedCourse()
                    navController.popBackStack()
                }
            )
        }
    }
}