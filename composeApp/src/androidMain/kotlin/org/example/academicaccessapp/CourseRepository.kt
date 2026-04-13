package org.example.academicaccessapp

import org.example.academicaccessapp.CourseEntity
import org.example.academicaccessapp.model.Course

class CourseRepository(
    private val dao: CourseDao
) {

    suspend fun seedCoursesIfNeeded() {
        if (dao.getCount() == 0) {
            dao.insertAll(
                listOf(
                    CourseEntity(
                        1,
                        "ITT108",
                        "Introduction to Information Technology",
                        "Overview of information technology concepts, computer systems, and digital literacy.",
                        3
                    ),
                    CourseEntity(
                        2,
                        "ITT109",
                        "Computer Applications",
                        "Use of office productivity software, internet tools, and digital communication platforms.",
                        3
                    ),
                    CourseEntity(
                        3,
                        "ITT103",
                        "Programming Techniques",
                        "Problem solving, algorithms, flowcharts, and programming fundamentals.",
                        3
                    ),
                    CourseEntity(
                        4,
                        "ITT200",
                        "Database Management Systems",
                        "Database concepts, relational models, normalization, and SQL queries.",
                        3
                    ),
                    CourseEntity(
                        5,
                        "ITT201",
                        "Web Development",
                        "Design and development of responsive websites using modern web technologies.",
                        3
                    ),
                    CourseEntity(
                        6,
                        "ITT202",
                        "Mobile App Development",
                        "Design principles and implementation of mobile applications.",
                        3
                    ),
                    CourseEntity(
                        7,
                        "ITT203",
                        "Computer Networks",
                        "Network devices, protocols, topology, and communication concepts.",
                        3
                    ),
                    CourseEntity(
                        8,
                        "ITT204",
                        "Cybersecurity Fundamentals",
                        "Threats, vulnerabilities, authentication, encryption, and security controls.",
                        3
                    ),
                    CourseEntity(
                        9,
                        "ITT205",
                        "Systems Analysis and Design",
                        "Planning, modelling, and designing information systems to solve business problems.",
                        3
                    ),
                    CourseEntity(
                        10,
                        "ITT206",
                        "Human Computer Interaction",
                        "User-centered design, usability, accessibility, and interface evaluation.",
                        3
                    )
                )
            )
        }
    }

    suspend fun getCourses(): List<Course> {
        return dao.getAllCourses().map {
            Course(
                id = it.id,
                code = it.code,
                title = it.title,
                description = it.description,
                credits = it.credits
            )
        }
    }
}