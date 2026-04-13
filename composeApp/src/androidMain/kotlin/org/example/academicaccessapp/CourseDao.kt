package org.example.academicaccessapp

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
@Dao
interface CourseDao {

    @Query("SELECT * FROM courses ORDER BY code ASC")
    suspend fun getAllCourses(): List<CourseEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(courses: List<CourseEntity>)

    @Query("SELECT COUNT(*) FROM courses")
    suspend fun getCount(): Int
}