package com.example.firebase.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.firebase.data.model.Course
import com.example.firebase.ui.theme.greenColor

@Composable
fun CourseItem(
    course: Course,
    onUpdateClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = course.courseName,
                fontWeight = FontWeight.Bold,
                color = greenColor
            )

            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Thời lượng: ${course.courseDuration}")
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Mô tả: ${course.courseDescription}")

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onUpdateClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cập nhật")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onDeleteClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Xóa")
            }
        }
    }
}