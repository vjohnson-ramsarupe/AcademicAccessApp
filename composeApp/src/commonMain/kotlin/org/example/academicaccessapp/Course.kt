package org.example.academicaccessapp.model

data class Course(
    val id: Int,
    val code: String,
    val title: String,
    val description: String,
    val credits: Int
)