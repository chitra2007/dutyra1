package com.dutyra.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.dutyra.app.data.DutyRepository
import com.dutyra.app.data.LessonsRepository
import com.dutyra.app.data.ProgressManager
import com.dutyra.app.data.UserPreferences
import com.dutyra.app.ui.screens.ChecklistScreen
import com.dutyra.app.ui.screens.DutyDetailScreen
import com.dutyra.app.ui.screens.HelpSupportScreen
import com.dutyra.app.ui.screens.HomeScreen
import com.dutyra.app.ui.screens.LessonsScreen
import com.dutyra.app.ui.screens.LoginScreen
import com.dutyra.app.ui.screens.OnboardingScreen
import com.dutyra.app.ui.screens.ProfileScreen
import com.dutyra.app.ui.screens.QuizScreen
import com.dutyra.app.ui.screens.RegistrationScreen
import com.dutyra.app.ui.screens.SearchScreen
import com.dutyra.app.ui.screens.SplashScreen
import com.dutyra.app.ui.screens.WelcomeScreen
import com.dutyra.app.ui.theme.DutyraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val progressManager = ProgressManager(applicationContext)
        val userPreferences = UserPreferences(applicationContext)

        setContent {
            DutyraTheme {
                DutyraApp(
                    progressManager = progressManager,
                    userPreferences = userPreferences
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DutyraApp(
    progressManager: ProgressManager,
    userPreferences: UserPreferences
) {
    val navController = rememberNavController()
    var completedIds by remember { mutableStateOf(progressManager.getCompletedDutyIds()) }
    var savedDutyIds by remember { mutableStateOf(progressManager.getSavedDutyIds()) }
    var completedLessonIds by remember { mutableStateOf(progressManager.getCompletedLessonIds()) }
    var checklistIds by remember { mutableStateOf(progressManager.getCompletedChecklistIds()) }
    var activityIds by remember { mutableStateOf(progressManager.getCompletedActivityIds()) }
    var bestQuizScore by remember { mutableIntStateOf(progressManager.getBestQuizScore()) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = currentRoute == "home" || currentRoute == "lessons" || currentRoute == "checklist" || currentRoute == "quiz"

    Scaffold(
        topBar = {
            if (showBottomBar) {
                TopAppBar(
                    title = { Text("Dutyra") },
                    actions = {
                        IconButton(onClick = { navController.navigate("search") }) {
                            Icon(Icons.Default.Search, contentDescription = "Search")
                        }
                        IconButton(onClick = { navController.navigate("profile") }) {
                            Icon(Icons.Default.Person, contentDescription = "Profile")
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == "home",
                        onClick = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = true }
                            }
                        },
                        icon = { Icon(Icons.Default.MenuBook, contentDescription = "Learn") },
                        label = { Text("Duties") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == "lessons",
                        onClick = {
                            navController.navigate("lessons") {
                                popUpTo("home")
                            }
                        },
                        icon = { Icon(Icons.Default.School, contentDescription = "Lessons") },
                        label = { Text("Lessons") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == "checklist",
                        onClick = {
                            navController.navigate("checklist") {
                                popUpTo("home")
                            }
                        },
                        icon = { Icon(Icons.Default.Checklist, contentDescription = "Checklist") },
                        label = { Text("Checklist") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == "quiz",
                        onClick = {
                            navController.navigate("quiz") {
                                popUpTo("home")
                            }
                        },
                        icon = { Icon(Icons.Default.Quiz, contentDescription = "Quiz") },
                        label = { Text("Quiz") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("splash") {
                SplashScreen(
                    onSplashComplete = {
                        navController.navigate("welcome") {
                            popUpTo("splash") { inclusive = true }
                        }
                    }
                )
            }
            composable("welcome") {
                WelcomeScreen(
                    onGetStarted = {
                        navController.navigate("onboarding") {
                            popUpTo("welcome") { inclusive = true }
                        }
                    }
                )
            }
            composable("onboarding") {
                OnboardingScreen(
                    onFinish = {
                        val nextRoute = when {
                            userPreferences.isLoggedIn() -> "home"
                            userPreferences.isRegistered() -> "login"
                            else -> "register"
                        }
                        navController.navigate(nextRoute) {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    }
                )
            }
            composable("login") {
                LoginScreen(
                    onLoginAttempt = { email, password ->
                        userPreferences.validateLogin(email, password)
                    },
                    onLoginSuccess = {
                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    onResetPassword = { email, newPassword ->
                        userPreferences.resetPassword(email, newPassword)
                    },
                    onNavigateToRegister = {
                        navController.navigate("register") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                )
            }
            composable("register") {
                RegistrationScreen(
                    onRegisterSuccess = { name, email, password ->
                        userPreferences.registerUser(name, email, password)
                        navController.navigate("home") {
                            popUpTo("register") { inclusive = true }
                        }
                    }
                )
            }
            composable("home") {
                HomeScreen(
                    duties = DutyRepository.duties,
                    completedIds = completedIds,
                    savedDutyIds = savedDutyIds,
                    completedActivityIds = activityIds,
                    onToggleActivity = { id ->
                        activityIds = progressManager.toggleActivityItem(id)
                    },
                    onDutyClick = { dutyId ->
                        navController.navigate("detail/$dutyId")
                    },
                    onStartQuiz = {
                        navController.navigate("quiz") {
                            popUpTo("home")
                        }
                    }
                )
            }
            composable(
                route = "detail/{dutyId}",
                arguments = listOf(navArgument("dutyId") { type = NavType.IntType })
            ) { backStackEntry ->
                val dutyId = backStackEntry.arguments?.getInt("dutyId") ?: 1
                val duty = DutyRepository.duties.firstOrNull { it.id == dutyId }
                    ?: DutyRepository.duties.first()
                DutyDetailScreen(
                    duty = duty,
                    isCompleted = completedIds.contains(duty.id),
                    isSaved = savedDutyIds.contains(duty.id),
                    onToggleSave = {
                        savedDutyIds = progressManager.toggleSavedDuty(duty.id)
                    },
                    onToggleComplete = {
                        completedIds = progressManager.toggleDutyCompleted(duty.id)
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            composable("help") {
                HelpSupportScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable("lessons") {
                LessonsScreen(
                    lessons = LessonsRepository.lessons,
                    completedLessonIds = completedLessonIds,
                    onToggleLessonCompleted = { id ->
                        completedLessonIds = progressManager.toggleLessonCompleted(id)
                    }
                )
            }
            composable("checklist") {
                ChecklistScreen(
                    completedIds = checklistIds,
                    onToggleItem = { id ->
                        checklistIds = progressManager.toggleChecklistItem(id)
                    },
                    onReset = {
                        checklistIds = progressManager.resetChecklist()
                    }
                )
            }
            composable("search") {
                SearchScreen(
                    duties = DutyRepository.duties,
                    lessons = LessonsRepository.lessons,
                    onDutyClick = { dutyId ->
                        navController.navigate("detail/$dutyId")
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            composable("help") {
                HelpSupportScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable("profile") {
                var currentName by remember { mutableStateOf(userPreferences.getUserName()) }
                ProfileScreen(
                    userName = currentName,
                    userEmail = userPreferences.getUserEmail(),
                    dutiesLearned = completedIds.size,
                    totalDuties = DutyRepository.duties.size,
                    lessonsCompleted = completedLessonIds.size,
                    totalLessons = LessonsRepository.lessons.size,
                    savedDutiesCount = savedDutyIds.size,
                    bestQuizScore = bestQuizScore,
                    totalQuizQuestions = DutyRepository.quizQuestions.size,
                    onUpdateName = { newName ->
                        userPreferences.updateUserName(newName)
                        currentName = userPreferences.getUserName()
                    },
                    onOpenHelp = {
                        navController.navigate("help")
                    },
                    onLogout = {
                        userPreferences.logout()
                        navController.navigate("login") {
                            popUpTo("home") { inclusive = true }
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            composable("help") {
                HelpSupportScreen(
                    onBack = { navController.popBackStack() }
                )
            }
            composable("quiz") {
                QuizScreen(
                    questions = DutyRepository.quizQuestions,
                    bestScore = bestQuizScore,
                    onQuizFinished = { score ->
                        progressManager.saveQuizScore(score)
                        bestQuizScore = progressManager.getBestQuizScore()
                    }
                )
            }
        }
    }
}
