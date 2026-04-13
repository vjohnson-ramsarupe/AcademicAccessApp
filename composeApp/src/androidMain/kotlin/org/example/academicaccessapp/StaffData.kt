package org.example.academicaccessapp

import org.example.academicaccessapp.model.StaffMember

object StaffData {
    val members = listOf(
        StaffMember(
            1,
            "Dr. Joe Brown",
            "Head of Department",
            "87683579198",
            "hod@pu.edu.jm",
            "https://picsum.photos/300?1"
        ),
        StaffMember(
            2,
            "Mr. Kevin Ryman",
            "Senior Lecturer",
            "8765984321",
            "kevin.ryman@pu.edu.jm",
            "https://picsum.photos/300?2"
        ),
        StaffMember(
            3,
            "Ms. Lara Blao",
            "Lecturer",
            "8765895103",
            "lara.blao@pu.edu.jm",
            "https://picsum.photos/300?3"
        ),
        StaffMember(
            4,
            "Mrs. Jada Reece",
            "Programme Coordinator",
            "8765718004",
            "jada.reece@pu.edu.jm",
            "https://picsum.photos/300?4"
        ),
        StaffMember(
            5,
            "Mr. Dale Fork",
            "Admissions Officer",
            "8769854213",
            "admissions@pu.edu.jm",
            "https://picsum.photos/300?5"
        )
    )
}