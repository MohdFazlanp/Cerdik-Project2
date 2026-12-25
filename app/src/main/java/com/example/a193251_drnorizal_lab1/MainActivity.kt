
package com.example.cerdik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a193251_drnorizal_lab1.UserViewModel

// Cerdik color palette
private val CerdikGreen = Color(0xFF6254D9)
private val CerdikDark = Color(0xFF252344)
private val PageBackground = Color(0xFFF5F3FF)
private val MutedText = Color(0xFF85819A)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            com.example.a193251_drnorizal_lab1.ui.theme.CerdikTheme {
                com.example.a193251_drnorizal_lab1.AppNavigation()
            }
        }
    }
}

// ==========================================
// CERDIK HOME SCREEN
// ==========================================

@Composable
fun CerdikHomeScreen(
    userViewModel: UserViewModel = viewModel(),
    onOpenProfile: () -> Unit = {},
    onOpenActivities: () -> Unit = {}
) {

    // Observe shared user data from ViewModel
    val userData by userViewModel.userData.collectAsState()

    var welcomeMessage by remember {
        mutableStateOf("")
    }

    var isNameValid by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PageBackground)
    ) {

        // Main content: vertically scrollable
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp)
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            // App logo and welcome text
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {

                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(17.dp))
                        .background(Color(0xFFE8E5FF)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🌱",
                        fontSize = 30.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Cerdik",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = CerdikGreen
                    )

                    Text(
                        text = "Matric No: A193251",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = CerdikDark
                    )

                    Text(
                        text = "Learn something new today!",
                        fontSize = 13.sp,
                        color = MutedText
                    )
                }

                // Profile icon
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE8E5FF))
                        .clickable(onClick = onOpenProfile),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "👤",
                        fontSize = 23.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Learning statistics
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                StatPill(
                    icon = "🏆",
                    value = "0/2",
                    color = Color(0xFF6C63D9),
                    modifier = Modifier.weight(1f)
                )

                StatPill(
                    icon = "🪙",
                    value = "2",
                    color = Color(0xFF4F86E8),
                    modifier = Modifier.weight(1f)
                )

                StatPill(
                    icon = "🔥",
                    value = "1",
                    color = Color(0xFF35A7A0),
                    modifier = Modifier.weight(1f)
                )

                StatPill(
                    icon = "❤️",
                    value = "5/5",
                    color = Color(0xFF8A72D6),
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            // Bookmark Progress Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 5.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = "Bookmarked Questions",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                fontStyle = FontStyle.Italic,
                                color = CerdikDark
                            )

                            Spacer(modifier = Modifier.height(5.dp))

                            Text(
                                text = "0/16 Completed",
                                fontSize = 12.sp,
                                color = MutedText
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = Color.Red
                        ) {

                            Text(
                                text = "🪙 6",
                                modifier = Modifier.padding(
                                    horizontal = 13.dp,
                                    vertical = 8.dp
                                ),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(13.dp))

                    LinearProgressIndicator(
                        progress = { 0f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(CircleShape),
                        color = CerdikGreen,
                        trackColor = Color(0xFFE2DFF0)
                    )
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Welcome form
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                ),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Welcome to Cerdik!",
                        style = MaterialTheme.typography.titleLarge,
                        color = CerdikDark
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Name is managed by shared ViewModel
                    OutlinedTextField(
                        value = userData.userName,
                        onValueChange = {
                            userViewModel.updateUserName(it)
                        },
                        label = {
                            Text("Enter your name")
                        },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {

                            isNameValid =
                                userData.userName.isNotBlank()

                            welcomeMessage = if (isNameValid) {
                                "Welcome back, ${userData.userName.trim()}!"
                            } else {
                                "Please enter your name."
                            }

                            if (isNameValid) {
                                onOpenActivities()
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Start Learning")
                    }

                    if (welcomeMessage.isNotEmpty()) {

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = welcomeMessage,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isNameValid) {
                                CerdikGreen
                            } else {
                                Color.Red
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Quiz section
            Text(
                text = "My Quizzes",
                style = MaterialTheme.typography.headlineMedium,
                color = CerdikDark
            )

            Text(
                text = "Choose a subject to start learning",
                fontSize = 13.sp,
                color = MutedText
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Mathematics
            QuizCard(
                emoji = "🔢",
                title = "Mathematics",
                subtitle = "Whole Numbers up to 100",
                iconBackground = Color(0xFFE8E5FF),
                accent = Color(0xFF6254D9)
            )

            // Science
            QuizCard(
                emoji = "🔬",
                title = "Science",
                subtitle = "Scientific Skills",
                iconBackground = Color(0xFFDDEBFF),
                accent = Color(0xFF4F86E8)
            )

            // English
            QuizCard(
                emoji = "🌿",
                title = "English",
                subtitle = "Listening Skills",
                iconBackground = Color(0xFFD9F5F0),
                accent = Color(0xFF269E91)
            )

            // Bahasa Melayu
            QuizCard(
                emoji = "📚",
                title = "Bahasa Melayu",
                subtitle = "Kemahiran Mendengar dan Bertutur",
                iconBackground = Color(0xFFE4EDFF),
                accent = Color(0xFF6486D8)
            )

            // Pendidikan Islam
            QuizCard(
                emoji = "🕌",
                title = "Pendidikan Islam",
                subtitle = "Al-Quran (Tilawah)",
                iconBackground = Color(0xFFFFE4EF),
                accent = Color(0xFFD85F91)
            )

            Spacer(modifier = Modifier.height(20.dp))
        }

        // Bottom navigation
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(
                    top = 10.dp,
                    bottom = 12.dp,
                    start = 4.dp,
                    end = 4.dp
                ),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {

            NavItem(
                icon = "⌂",
                label = "Home",
                selected = true
            )

            NavItem(
                icon = "▣",
                label = "Learn",
                selected = false,
                onClick = onOpenActivities
            )

            NavItem(
                icon = "✦",
                label = "Practice",
                selected = false,
                onClick = onOpenActivities
            )

            NavItem(
                icon = "▤",
                label = "Class",
                selected = false,
                onClick = onOpenProfile
            )

            NavItem(
                icon = "●",
                label = "Extras",
                selected = false,
                onClick = onOpenProfile
            )
        }
    }
}

// ==========================================
// STATISTICS PILL
// ==========================================

@Composable
fun StatPill(
    icon: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .height(49.dp)
            .clip(RoundedCornerShape(25.dp))
            .background(color)
            .padding(horizontal = 7.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = icon,
            fontSize = 17.sp
        )

        Spacer(modifier = Modifier.width(4.dp))

        Text(
            text = value,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            maxLines = 1
        )
    }
}

// ==========================================
// EXPANDABLE QUIZ CARD
// ==========================================

@Composable
fun QuizCard(
    emoji: String,
    title: String,
    subtitle: String,
    iconBackground: Color,
    accent: Color
) {

    var expanded by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 15.dp)
            .animateContentSize()
            .clickable {
                expanded = !expanded
            },
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {

        Column(
            modifier = Modifier.padding(15.dp)
        ) {

            // Main subject information
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(82.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(iconBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = emoji,
                        fontSize = 37.sp
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Box(
                            modifier = Modifier
                                .size(27.dp)
                                .clip(CircleShape)
                                .background(accent.copy(alpha = 0.13f)),
                            contentAlignment = Alignment.Center
                        ) {

                            Text(
                                text = "✓",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = accent
                            )
                        }

                        Spacer(modifier = Modifier.width(7.dp))

                        Text(
                            text = title,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = CerdikDark,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = subtitle,
                        fontSize = 14.sp,
                        color = Color(0xFF777D85),
                        lineHeight = 19.sp
                    )
                }
            }

            // Expandable information
            if (expanded) {

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "About this subject",
                    style = MaterialTheme.typography.titleMedium,
                    color = accent
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Explore $title and practise your skills. " +
                            "Tap this card again to collapse the details.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CerdikDark
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Tap to collapse ▲",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = accent
                )

            } else {

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Tap to see details ▼",
                    fontSize = 11.sp,
                    color = MutedText
                )
            }
        }
    }
}

// ==========================================
// BOTTOM NAVIGATION ITEM
// ==========================================

@Composable
fun NavItem(
    icon: String,
    label: String,
    selected: Boolean,
    onClick: () -> Unit = {}
) {

    val itemColor = if (selected) {
        CerdikGreen
    } else {
        Color(0xFFA3A9B7)
    }

    Column(
        modifier = Modifier
            .width(68.dp)
            .padding(vertical = 2.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = icon,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = itemColor
        )

        Spacer(modifier = Modifier.height(3.dp))

        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = if (selected) {
                FontWeight.Bold
            } else {
                FontWeight.Normal
            },
            color = itemColor
        )
    }
}

// ==========================================
// PREVIEW
// ==========================================

@Preview(
    showBackground = true,
    showSystemUi = true,
    name = "Cerdik Home Screen",
    widthDp = 393,
    heightDp = 852
)
@Composable
fun CerdikHomeScreenPreview() {

    com.example.a193251_drnorizal_lab1.ui.theme.CerdikTheme {
        CerdikHomeScreen()
    }
}
