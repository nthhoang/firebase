package com.example.firebase.data.repository

import com.example.firebase.data.model.Course
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class CourseRepository(
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {
    private val courseCollection = firestore.collection("Courses")

    suspend fun addCourse(
        courseName: String,
        courseDuration: String,
        courseDescription: String
    ) {
        val newDoc = courseCollection.document()
        val course = Course(
            courseID = newDoc.id,
            courseName = courseName.trim(),
            courseDuration = courseDuration.trim(),
            courseDescription = courseDescription.trim()
        )
        newDoc.set(course).await()
    }

    suspend fun getAllCourses(): List<Course> {
        val snapshot = courseCollection.get().await()
        return snapshot.documents.mapNotNull { it.toObject(Course::class.java) }
    }

    suspend fun getCourseById(courseID: String): Course? {
        val snapshot = courseCollection.document(courseID).get().await()
        return snapshot.toObject(Course::class.java)
    }

    suspend fun updateCourse(course: Course) {
        courseCollection.document(course.courseID).set(course).await()
    }

    suspend fun deleteCourse(courseID: String) {
        courseCollection.document(courseID).delete().await()
    }
}