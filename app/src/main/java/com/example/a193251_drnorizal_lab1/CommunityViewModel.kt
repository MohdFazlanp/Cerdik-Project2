
package com.example.a193251_drnorizal_lab1

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class CommunityUiState(
    val posts: List<CommunityPost> = emptyList(),
    val isLoading: Boolean = false,
    val isPublishing: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class CommunityViewModel : ViewModel() {

    private val repository = CommunityRepository()

    private val _uiState =
        MutableStateFlow(CommunityUiState())

    val uiState: StateFlow<CommunityUiState> =
        _uiState.asStateFlow()

    // Load community posts
    fun loadPosts() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val posts = repository.getPosts()

                _uiState.value = _uiState.value.copy(
                    posts = posts,
                    isLoading = false
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Unable to load community posts."
                )
            }
        }
    }

    // Publish a new post
    fun addPost(
        userName: String,
        title: String,
        content: String
    ) {
        if (userName.isBlank() ||
            title.isBlank() ||
            content.isBlank()
        ) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please complete all fields."
            )
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isPublishing = true,
                errorMessage = null,
                successMessage = null
            )

            try {
                val post = CommunityPost(
                    userName = userName.trim(),
                    title = title.trim(),
                    content = content.trim()
                )

                repository.addPost(post)

                _uiState.value = _uiState.value.copy(
                    isPublishing = false,
                    successMessage = "Post published successfully!"
                )

                loadPosts()

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isPublishing = false,
                    errorMessage = "Unable to publish post. Please try again."
                )
            }
        }
    }
}
