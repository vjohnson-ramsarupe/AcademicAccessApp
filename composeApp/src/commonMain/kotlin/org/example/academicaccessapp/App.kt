package org.example.academicaccessapp
import androidx.activity.compose.BackHandler
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import org.example.academicaccessapp.model.Course
import org.example.academicaccessapp.model.StaffMember
import org.example.academicaccessapp.screens.AdmissionsScreen
import org.example.academicaccessapp.screens.CoursesScreen
import org.example.academicaccessapp.screens.DirectoryScreen
import org.example.academicaccessapp.screens.HomeScreen
import org.example.academicaccessapp.screens.SocialScreen
import org.example.academicaccessapp.theme.AppTheme
import org.example.academicaccessapp.theme.PUBlue

enum class Screen {
    HOME, DIRECTORY, COURSES, ADMISSIONS, SOCIAL
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(
    staffMembers: List<StaffMember>,
    courses: List<Course>,
    onCallClick: (String) -> Unit,
    onEmailClick: (String) -> Unit,
    onApplyClick: () -> Unit,
    onFacebookClick: () -> Unit,
    onTwitterClick: () -> Unit,
    onInstagramClick: () -> Unit,
    onFabEmailHod: () -> Unit
) {
    val backStack = remember { mutableStateListOf(Screen.HOME) }
    val currentScreen = backStack.last()

    BackHandler(enabled = backStack.size > 1) {
        backStack.removeLast()
    }

    AppTheme {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = when (currentScreen) {
                                Screen.HOME -> "Academic Access App"
                                Screen.DIRECTORY -> "Directory"
                                Screen.COURSES -> "Courses"
                                Screen.ADMISSIONS -> "Admissions"
                                Screen.SOCIAL -> "Social Media"
                            }
                        )
                    },
                    navigationIcon = {
                        if (backStack.size > 1) {
                            IconButton(
                                onClick = { backStack.removeLast() }
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ArrowBack,
                                    contentDescription = "Back"
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = PUBlue,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onFabEmailHod
                ) {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "Email HOD"
                    )
                }
            }
        ) { paddingValues ->
            when (currentScreen) {
                Screen.HOME -> HomeScreen(
                    paddingValues = paddingValues,
                    onDirectoryClick = { backStack.add(Screen.DIRECTORY) },
                    onCoursesClick = { backStack.add(Screen.COURSES) },
                    onAdmissionsClick = { backStack.add(Screen.ADMISSIONS) },
                    onSocialClick = { backStack.add(Screen.SOCIAL) }
                )

                Screen.DIRECTORY -> DirectoryScreen(
                    paddingValues = paddingValues,
                    staffMembers = staffMembers,
                    onCallClick = onCallClick,
                    onEmailClick = onEmailClick
                )

                Screen.COURSES -> CoursesScreen(
                    paddingValues = paddingValues,
                    courses = courses
                )

                Screen.ADMISSIONS -> AdmissionsScreen(
                    paddingValues = paddingValues,
                    onApplyClick = onApplyClick
                )

                Screen.SOCIAL -> SocialScreen(
                    paddingValues = paddingValues,
                    onFacebookClick = onFacebookClick,
                    onTwitterClick = onTwitterClick,
                    onInstagramClick = onInstagramClick
                )
            }
        }
    }
}