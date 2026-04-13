package org.example.academicaccessapp




import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.lifecycleScope
import org.example.academicaccessapp.CourseRepository
import org.example.academicaccessapp.DatabaseProvider
import org.example.academicaccessapp.model.Course
import org.example.academicaccessapp.StaffData
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private var courses: List<Course> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val actions = AndroidActions(this)
        val repository = CourseRepository(DatabaseProvider.getDatabase(this).courseDao())

        lifecycleScope.launch {
            repository.seedCoursesIfNeeded()
            courses = repository.getCourses()

            setContent {
                App(
                    staffMembers = StaffData.members,
                    courses = courses,
                    onCallClick = { actions.dial(it) },
                    onEmailClick = { actions.email(it) },
                    onApplyClick = { actions.openAdmissions() },
                    onFacebookClick = { actions.openWebView("Facebook", "https://www.facebook.com/pujamaica") },
                    onTwitterClick = { actions.openWebView("Twitter", "https://x.com/pujamaica") },
                    onInstagramClick = { actions.openWebView("Instagram", "https://www.instagram.com/pujamaica/") },
                    onFabEmailHod = { actions.email("hod@pu.edu.jm", "Message to HOD") }
                )
            }
        }
    }
}