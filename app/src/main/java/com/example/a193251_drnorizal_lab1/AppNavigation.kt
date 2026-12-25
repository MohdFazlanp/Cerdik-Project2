
package com.example.a193251_drnorizal_lab1

import com.example.cerdik.CerdikHomeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

// ==========================================
// NAVIGATION ROUTES
// ==========================================

private object AppRoutes {
    const val HOME = "home"
    const val PROFILE = "profile"
    const val ACTIVITIES = "activities"
    const val QUIZ = "quiz"
    const val SUMMARY = "summary"
    const val RESOURCES = "resources"
    const val COMMUNITY = "community"
    const val QR_SCANNER = "qr_scanner"
}

// ==========================================
// CERDIK COLORS
// ==========================================

private val PageBackground = Color(0xFFF5F3FF)
private val CerdikPurple = Color(0xFF6254D9)
private val CerdikDark = Color(0xFF252344)
private val CorrectGreen = Color(0xFF269E63)
private val IncorrectRed = Color(0xFFB3261E)

// ==========================================
// QUIZ QUESTION DATA CLASS
// ==========================================

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int
)

// ==========================================
// QUIZ QUESTIONS FOR FIVE SUBJECTS
// ==========================================

fun getQuestionsForSubject(subject: String): List<QuizQuestion> {

    return when (subject) {

        "Mathematics" -> listOf(
            QuizQuestion(
                "What is 25 + 15?",
                listOf("30", "35", "40", "45"),
                2
            ),
            QuizQuestion(
                "What is 50 - 20?",
                listOf("20", "30", "40", "50"),
                1
            ),
            QuizQuestion(
                "What is 6 x 4?",
                listOf("20", "24", "28", "30"),
                1
            ),
            QuizQuestion(
                "What is 36 divided by 6?",
                listOf("4", "5", "6", "7"),
                2
            ),
            QuizQuestion(
                "Which number is the largest?",
                listOf("45", "67", "32", "58"),
                1
            )
        )

        "Science" -> listOf(
            QuizQuestion(
                "Which part of a plant absorbs water?",
                listOf("Flower", "Root", "Leaf", "Fruit"),
                1
            ),
            QuizQuestion(
                "What do humans need to breathe?",
                listOf("Oxygen", "Nitrogen", "Carbon dioxide", "Helium"),
                0
            ),
            QuizQuestion(
                "Which animal lays eggs?",
                listOf("Cat", "Cow", "Chicken", "Dog"),
                2
            ),
            QuizQuestion(
                "What is the main source of energy for Earth?",
                listOf("Moon", "Sun", "Stars", "Wind"),
                1
            ),
            QuizQuestion(
                "Which state of matter has a fixed shape?",
                listOf("Liquid", "Gas", "Solid", "Steam"),
                2
            )
        )

        "English" -> listOf(
            QuizQuestion(
                "Choose the correct spelling.",
                listOf("Apel", "Apple", "Aple", "Appel"),
                1
            ),
            QuizQuestion(
                "What is the opposite of 'Happy'?",
                listOf("Joyful", "Sad", "Excited", "Glad"),
                1
            ),
            QuizQuestion(
                "Choose the correct sentence.",
                listOf(
                    "She are happy.",
                    "She am happy.",
                    "She is happy.",
                    "She be happy."
                ),
                2
            ),
            QuizQuestion(
                "What is the plural of 'Child'?",
                listOf("Childs", "Children", "Childes", "Childrens"),
                1
            ),
            QuizQuestion(
                "Which word is a noun?",
                listOf("Run", "Beautiful", "Teacher", "Quickly"),
                2
            )
        )

        "Bahasa Melayu" -> listOf(
            QuizQuestion(
                "Apakah lawan bagi perkataan 'besar'?",
                listOf("Tinggi", "Kecil", "Panjang", "Luas"),
                1
            ),
            QuizQuestion(
                "Pilih ejaan yang betul.",
                listOf("Sekolah", "Skolah", "Sekola", "Sakolah"),
                0
            ),
            QuizQuestion(
                "Yang manakah kata nama?",
                listOf("Berlari", "Cantik", "Meja", "Cepat"),
                2
            ),
            QuizQuestion(
                "Apakah penjodoh bilangan bagi seekor kucing?",
                listOf("Buah", "Ekor", "Batang", "Helai"),
                1
            ),
            QuizQuestion(
                "Pilih perkataan yang bermaksud gembira.",
                listOf("Sedih", "Marah", "Suka", "Takut"),
                2
            )
        )

        "Pendidikan Islam" -> listOf(
            QuizQuestion(
                "Berapakah bilangan rukun Islam?",
                listOf("3", "4", "5", "6"),
                2
            ),
            QuizQuestion(
                "Apakah kitab suci umat Islam?",
                listOf("Injil", "Taurat", "Al-Quran", "Zabur"),
                2
            ),
            QuizQuestion(
                "Berapakah bilangan surah dalam Al-Quran?",
                listOf("100", "110", "114", "120"),
                2
            ),
            QuizQuestion(
                "Apakah surah pertama dalam Al-Quran?",
                listOf("Al-Baqarah", "Al-Fatihah", "An-Nas", "Al-Ikhlas"),
                1
            ),
            QuizQuestion(
                "Berapakah bilangan rukun iman?",
                listOf("4", "5", "6", "7"),
                2
            )
        )

        else -> emptyList()
    }
}

// ==========================================
// MAIN APP NAVIGATION
// ==========================================

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    // One shared ViewModel for all screens
    val userViewModel: UserViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.HOME
    ) {

        // Screen 1: Home
        composable(AppRoutes.HOME) {
            CerdikHomeScreen(
                userViewModel = userViewModel,
                onOpenProfile = {
                    navController.navigate(AppRoutes.PROFILE)
                },
                onOpenActivities = {
                    navController.navigate(AppRoutes.ACTIVITIES)
                }
            )
        }

        // Screen 2: User Profile
        composable(AppRoutes.PROFILE) {
            UserProfileScreen(
                navController = navController,
                userViewModel = userViewModel
            )
        }

        // Screen 3: Learning Activities
        composable(AppRoutes.ACTIVITIES) {
            LearningActivitiesScreen(
                navController = navController,
                userViewModel = userViewModel
            )
        }

        // Screen 4: Functional Quiz
        composable(AppRoutes.QUIZ) {
            QuizScreen(
                navController = navController,
                userViewModel = userViewModel
            )
        }

        // Screen 5: Learning Summary
        composable(AppRoutes.SUMMARY) {
            ProfileSummaryScreen(
                navController = navController,
                userViewModel = userViewModel
            )
        }

        // Screen 6: Learning Resources (Open Library API)
        composable(AppRoutes.RESOURCES) {
            LearningResourcesScreen(
                navController = navController
            )
        }

        // Screen 7: Community (Firebase Firestore)
        composable(AppRoutes.COMMUNITY) {
            CommunityScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Screen 8: QR Scanner (CameraX + ML Kit)
        composable(AppRoutes.QR_SCANNER) {
            QrScannerScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

// ==========================================
// SCREEN 2: USER PROFILE
// ==========================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserProfileScreen(
    navController: NavHostController,
    userViewModel: UserViewModel
) {

    val userData by userViewModel.userData.collectAsState()

    val subjects = listOf(
        "Mathematics",
        "Science",
        "English",
        "Bahasa Melayu",
        "Pendidikan Islam"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("User Profile") }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PageBackground)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "🌱",
                fontSize = 48.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Welcome to Cerdik!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = CerdikPurple
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Tell us about yourself.",
                color = CerdikDark
            )

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 4.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Text(
                        text = "Your Information",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CerdikDark
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedTextField(
                        value = userData.userName,
                        onValueChange = userViewModel::updateUserName,
                        label = { Text("Your Name") },
                        placeholder = { Text("Enter your name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        text = "Choose Your Favourite Subject",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = CerdikDark
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    subjects.forEach { subject ->

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            RadioButton(
                                selected = userData.selectedSubject == subject,
                                onClick = {
                                    userViewModel.updateSelectedSubject(subject)
                                }
                            )

                            Text(
                                text = subject,
                                modifier = Modifier.padding(start = 8.dp),
                                color = CerdikDark
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (
                        userData.userName.isNotBlank() &&
                        userData.selectedSubject.isNotBlank()
                    ) {
                        navController.navigate(AppRoutes.SUMMARY)
                    }
                },
                enabled = userData.userName.isNotBlank() &&
                        userData.selectedSubject.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View My Profile")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    navController.navigate(AppRoutes.ACTIVITIES)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Explore Learning Activities")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back to Home")
            }

            if (
                userData.userName.isBlank() ||
                userData.selectedSubject.isBlank()
            ) {

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Enter your name and select a subject to continue.",
                    color = IncorrectRed,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

// ==========================================
// SCREEN 3: LEARNING ACTIVITIES
// ==========================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningActivitiesScreen(
    navController: NavHostController,
    userViewModel: UserViewModel
) {

    val subjects = listOf(
        "Mathematics",
        "Science",
        "English",
        "Bahasa Melayu",
        "Pendidikan Islam"
    )

    val emojis = listOf(
        "🔢",
        "🔬",
        "🌿",
        "📚",
        "🕌"
    )

    val descriptions = listOf(
        "Whole Numbers up to 100",
        "Scientific Skills",
        "Listening Skills",
        "Listening and Speaking Skills",
        "Al-Quran (Tilawah)"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Learning Activities")
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PageBackground)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "📚",
                fontSize = 50.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Explore and Learn!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = CerdikPurple
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Choose a subject to practise your knowledge.",
                color = CerdikDark
            )

            // Open the new Learning Resources screen
            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    navController.navigate(AppRoutes.RESOURCES)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("📚 Explore Learning Resources")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    navController.navigate(AppRoutes.COMMUNITY)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("🌟 Join Learning Community")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    navController.navigate(AppRoutes.QR_SCANNER)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("📷 Scan QR Code")
            }

            Spacer(modifier = Modifier.height(24.dp))

            subjects.forEachIndexed { index, subject ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 3.dp
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Text(
                                text = emojis[index],
                                fontSize = 35.sp
                            )

                            Spacer(
                                modifier = Modifier.width(14.dp)
                            )

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {

                                Text(
                                    text = subject,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = CerdikDark
                                )

                                Text(
                                    text = descriptions[index],
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color.Gray
                                )
                            }
                        }

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Button(
                            onClick = {

                                userViewModel.updateSelectedQuizSubject(
                                    subject
                                )

                                navController.navigate(AppRoutes.QUIZ)
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {

                            Text("Start $subject Quiz")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Keep learning and improving every day! 🌱",
                color = CerdikPurple,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = {
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Back to Home")
            }
        }
    }
}

// ==========================================
// SCREEN 4: FUNCTIONAL QUIZ
// ==========================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    navController: NavHostController,
    userViewModel: UserViewModel
) {

    val userData by userViewModel.userData.collectAsState()

    val selectedSubject = userData.selectedQuizSubject

    val questions = remember(selectedSubject) {
        getQuestionsForSubject(selectedSubject)
    }

    var currentQuestionIndex by remember(selectedSubject) {
        mutableStateOf(0)
    }

    var selectedAnswer by remember(selectedSubject) {
        mutableStateOf<Int?>(null)
    }

    var score by remember(selectedSubject) {
        mutableStateOf(0)
    }

    var showFeedback by remember(selectedSubject) {
        mutableStateOf(false)
    }

    val currentQuestion = questions.getOrNull(currentQuestionIndex)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("$selectedSubject Quiz")
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PageBackground)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            if (questions.isEmpty()) {

                Text(
                    text = "No quiz questions available.",
                    style = MaterialTheme.typography.titleLarge,
                    color = CerdikDark
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        navController.popBackStack()
                    }
                ) {
                    Text("Back to Learning Activities")
                }

            } else if (currentQuestion != null) {

                // Quiz heading
                Text(
                    text = "✏️",
                    fontSize = 48.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = selectedSubject,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = CerdikPurple
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Question progress
                Text(
                    text = "Question ${currentQuestionIndex + 1} of ${questions.size}",
                    color = CerdikDark,
                    fontWeight = FontWeight.Medium
                )

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = {
                        (currentQuestionIndex + 1).toFloat() /
                                questions.size.toFloat()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp),
                    color = CerdikPurple,
                    trackColor = Color(0xFFE2DFF0)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Question card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Question ${currentQuestionIndex + 1}",
                            color = CerdikPurple,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = currentQuestion.question,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = CerdikDark
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        // Multiple-choice answers
                        currentQuestion.options.forEachIndexed { index, option ->

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                RadioButton(
                                    selected = selectedAnswer == index,
                                    enabled = !showFeedback,
                                    onClick = {
                                        selectedAnswer = index
                                    }
                                )

                                Text(
                                    text = option,
                                    modifier = Modifier
                                        .weight(1f)
                                        .padding(start = 8.dp),
                                    color = CerdikDark
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Answer feedback
                if (showFeedback) {

                    val isCorrect =
                        selectedAnswer == currentQuestion.correctAnswer

                    Text(
                        text = if (isCorrect) {
                            "Correct! Well done! 🎉"
                        } else {
                            "Incorrect. Correct answer: " +
                                    currentQuestion.options[
                                        currentQuestion.correctAnswer
                                    ]
                        },
                        color = if (isCorrect) {
                            CorrectGreen
                        } else {
                            IncorrectRed
                        },
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Quiz action button
                Button(
                    onClick = {

                        if (!showFeedback) {

                            // Check selected answer
                            if (
                                selectedAnswer ==
                                currentQuestion.correctAnswer
                            ) {
                                score++
                            }

                            showFeedback = true

                        } else {

                            if (
                                currentQuestionIndex <
                                questions.lastIndex
                            ) {

                                // Move to next question
                                currentQuestionIndex++

                                selectedAnswer = null
                                showFeedback = false

                            } else {

                                // Save final quiz result
                                userViewModel.addQuizResult(
                                    subject = selectedSubject,
                                    score = score,
                                    totalQuestions = questions.size
                                )

                                // Navigate to Learning Summary
                                navController.navigate(AppRoutes.SUMMARY) {
                                    popUpTo(AppRoutes.QUIZ) {
                                        inclusive = true
                                    }
                                }
                            }
                        }
                    },
                    enabled = showFeedback || selectedAnswer != null,
                    modifier = Modifier.fillMaxWidth()
                ) {

                    Text(
                        text = when {
                            !showFeedback -> "Check Answer"
                            currentQuestionIndex == questions.lastIndex ->
                                "Finish Quiz"
                            else -> "Next Question"
                        }
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Current score
                Text(
                    text = "Current Score: $score",
                    color = CerdikPurple,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = {
                        navController.popBackStack()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Exit Quiz")
                }
            }
        }
    }
}

// ==========================================
// SCREEN 5: LEARNING SUMMARY
// ==========================================

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSummaryScreen(
    navController: NavHostController,
    userViewModel: UserViewModel
) {

    val userData by userViewModel.userData.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Learning Summary") }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PageBackground)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "🎉",
                fontSize = 56.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Your Learning Summary",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = CerdikPurple
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Student information card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Student Information",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CerdikDark
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Name",
                        color = CerdikPurple
                    )

                    Text(
                        text = userData.userName,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = CerdikDark
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Favourite Subject",
                        color = CerdikPurple
                    )

                    Text(
                        text = userData.selectedSubject,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = CerdikDark
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Quiz results card
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Quiz Results",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = CerdikPurple
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    if (userData.quizResults.isEmpty()) {

                        Text(
                            text = "No completed quizzes yet.",
                            color = CerdikDark
                        )

                    } else {

                        userData.quizResults.forEach { result ->

                            Text(
                                text = result.subject,
                                fontWeight = FontWeight.Bold,
                                color = CerdikDark
                            )

                            Text(
                                text = "Score: ${result.score}/${result.totalQuestions}",
                                color = CerdikPurple
                            )

                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    navController.navigate(AppRoutes.ACTIVITIES)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Continue Learning")
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedButton(
                onClick = {
                    navController.popBackStack(
                        route = AppRoutes.HOME,
                        inclusive = false
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Return to Cerdik Home")
            }
        }
    }
}
