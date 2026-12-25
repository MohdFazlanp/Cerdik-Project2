
package com.example.a193251_drnorizal_lab1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunityScreen(
    onBackClick: () -> Unit,
    communityViewModel: CommunityViewModel = viewModel()
) {
    val uiState by communityViewModel.uiState.collectAsState()

    var userName by remember { mutableStateOf("") }
    var postTitle by remember { mutableStateOf("") }
    var postContent by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        communityViewModel.loadPosts()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Community") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("← Back")
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Learn Together! 🌟",
                style = MaterialTheme.typography.headlineSmall,
                color = Color(0xFF6650D9)
            )

            Text(
                text = "Share your learning experiences and ideas.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = userName,
                onValueChange = { userName = it },
                label = { Text("Your name") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = postTitle,
                onValueChange = { postTitle = it },
                label = { Text("Post title") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = postContent,
                onValueChange = { postContent = it },
                label = { Text("Share something...") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    communityViewModel.addPost(
                        userName = userName,
                        title = postTitle,
                        content = postContent
                    )

                    postTitle = ""
                    postContent = ""
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isPublishing
            ) {
                Text(
                    if (uiState.isPublishing) {
                        "Publishing..."
                    } else {
                        "Publish Post"
                    }
                )
            }

            uiState.successMessage?.let {
                Text(
                    text = it,
                    color = Color(0xFF2E7D32)
                )
            }

            uiState.errorMessage?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Community Posts",
                    style = MaterialTheme.typography.titleLarge
                )

                TextButton(
                    onClick = {
                        communityViewModel.loadPosts()
                    }
                ) {
                    Text("Refresh")
                }
            }

            when {
                uiState.isLoading -> {
                    CircularProgressIndicator()
                }

                uiState.posts.isEmpty() -> {
                    Text("No posts yet. Be the first to share!")
                }

                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.posts) { post ->
                            Card(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp)
                                ) {
                                    Text(
                                        text = post.title,
                                        style = MaterialTheme.typography.titleMedium
                                    )

                                    Text(
                                        text = "By ${post.userName}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color.Gray
                                    )

                                    Spacer(
                                        modifier = Modifier.height(8.dp)
                                    )

                                    Text(text = post.content)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
