package org.example.academicaccessapp

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "courses")
data class CourseEntity(
    @PrimaryKey val id: Int,
    val code: String,
    val title: String,
    val description: String,
    val credits: Int
)