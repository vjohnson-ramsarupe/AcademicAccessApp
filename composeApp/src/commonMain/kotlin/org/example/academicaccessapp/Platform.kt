package org.example.academicaccessapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform