package org.example.academicaccessapp.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.academicaccessapp.model.Course
import androidx.compose.foundation.lazy.items

@Composable
fun CoursesScreen(
    paddingValues: PaddingValues,
    courses: List<Course>
) {
    LazyColumn(
        modifier = Modifier.padding(paddingValues),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(courses) { course ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("${course.code} - ${course.title}", style = MaterialTheme.typography.titleMedium)
                    Text("Credits: ${course.credits}")
                    Text(course.description, modifier = Modifier.padding(top = 8.dp))
                }
            }
        }
    }
}