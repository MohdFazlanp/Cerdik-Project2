
package com.example.a193251_drnorizal_lab1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

private val ResourcePurple = Color(0xFF6254D9)
private val ResourceBackground = Color(0xFFF5F3FF)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningResourcesScreen(
    navController: NavController,
    resourcesViewModel: LearningResourcesViewModel = viewModel()
) {

    val uiState by resourcesViewModel.uiState.collectAsState()
    val bookmarks by resourcesViewModel.bookmarks.collectAsState()

    var searchQuery by remember {
        mutableStateOf("education")
    }

    LaunchedEffect(Unit) {
        resourcesViewModel.searchBooks("education")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Learning Resources",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    TextButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Text("← Back")
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ResourceBackground)
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            Text(
                text = "Discover and Explore! 📚",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = ResourcePurple
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Search educational books and discover new knowledge.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(18.dp))

            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Search books")
                },
                placeholder = {
                    Text("e.g. Mathematics, Science")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    resourcesViewModel.searchBooks(searchQuery)
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ResourcePurple
                )
            ) {
                Text("Search Books")
            }

            Spacer(modifier = Modifier.height(16.dp))

            when {

                uiState.isLoading -> {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator(
                                color = ResourcePurple
                            )

                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )

                            Text("Loading books...")
                        }
                    }
                }

                uiState.errorMessage != null -> {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {

                        Text(
                            text = uiState.errorMessage!!,
                            color = Color.Red
                        )

                        Spacer(
                            modifier = Modifier.height(10.dp)
                        )

                        Button(
                            onClick = {
                                resourcesViewModel.searchBooks(searchQuery)
                            }
                        ) {
                            Text("Try Again")
                        }
                    }
                }

                uiState.books.isEmpty() -> {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No books found. Try another keyword."
                        )
                    }
                }

                else -> {

                    Text(
                        text = "${uiState.books.size} books found",
                        fontWeight = FontWeight.Bold,
                        color = ResourcePurple
                    )

                    Spacer(
                        modifier = Modifier.height(10.dp)
                    )

                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        items(
                            items = uiState.books,
                            key = { book ->
                                book.key.ifBlank {
                                    book.title
                                }
                            }
                        ) { book ->

                            val isBookmarked = bookmarks.any {
                                it.bookKey == book.key
                            }

                            BookCard(
                                book = book,
                                isBookmarked = isBookmarked,
                                onBookmarkClick = {
                                    resourcesViewModel.toggleBookmark(book)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun BookCard(
    book: Book,
    isBookmarked: Boolean,
    onBookmarkClick: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "📖",
                style = MaterialTheme.typography.displaySmall
            )

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = book.title,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF252344),
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Author: ${
                        book.authors?.joinToString()
                            ?.takeIf { it.isNotBlank() }
                            ?: "Unknown"
                    }",
                    style = MaterialTheme.typography.bodySmall
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "First published: ${
                        book.firstPublishYear ?: "Not available"
                    }",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = onBookmarkClick,
                    contentPadding = PaddingValues(
                        horizontal = 12.dp,
                        vertical = 4.dp
                    )
                ) {
                    Text(
                        text = if (isBookmarked) {
                            "Saved ✓"
                        } else {
                            "☆ Bookmark"
                        }
                    )
                }
            }
        }
    }
}
