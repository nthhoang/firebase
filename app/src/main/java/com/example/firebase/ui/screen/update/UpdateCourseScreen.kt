package com.example.firebase.ui.screen.update

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.firebase.ui.theme.greenColor
import com.example.firebase.viewmodel.CourseUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateCourseScreen(
    uiState: CourseUiState,
    onUpdateCourse: (String, String, String, () -> Unit) -> Unit,
    onBack: () -> Unit
) {
    val course = uiState.selectedCourse

    if (course == null) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = if (uiState.isLoading) "Đang tải dữ liệu..." else "Không tìm thấy khóa học",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
        return
    }

    var courseName by remember(course.courseID) { mutableStateOf(course.courseName) }
    var courseDuration by remember(course.courseID) { mutableStateOf(course.courseDuration) }
    var courseDescription by remember(course.courseID) { mutableStateOf(course.courseDescription) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Cập nhật khóa học",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = greenColor
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Center
        ) {
            OutlinedTextField(
                value = course.courseID,
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                label = { Text("ID khóa học") },
                enabled = false,
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = courseName,
                onValueChange = { courseName = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Tên khóa học") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = courseDuration,
                onValueChange = { courseDuration = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Thời lượng") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = courseDescription,
                onValueChange = { courseDescription = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Mô tả") },
                minLines = 3
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    onUpdateCourse(
                        courseName,
                        courseDuration,
                        courseDescription
                    ) {
                        onBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading
            ) {
                Text(if (uiState.isLoading) "Đang cập nhật..." else "Cập nhật")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Quay lại")
            }
        }
    }
}