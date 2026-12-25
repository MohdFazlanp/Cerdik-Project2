
package com.example.a193251_drnorizal_lab1

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.launch

data class LearningResourcesUiState(
    val books: List<Book> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class LearningResourcesViewModel(application: Application) :
    AndroidViewModel(application) {

    private val repository = BookmarkRepository(
        CerdikDatabase.getDatabase(application).bookBookmarkDao()
    )

    private val _uiState =
        MutableStateFlow(LearningResourcesUiState())

    val uiState: StateFlow<LearningResourcesUiState> =
        _uiState.asStateFlow()

    // Observe saved bookmarks from Room.
    val bookmarks: StateFlow<List<BookBookmarkEntity>> =
        repository.allBookmarks.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Search books using Open Library API.
    fun searchBooks(query: String) {

        if (query.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "Please enter a book title or keyword."
            )
            return
        }

        viewModelScope.launch {

            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null
            )

            try {
                val response = RetrofitClient.api.searchBooks(query)

                _uiState.value = LearningResourcesUiState(
                    books = response.books,
                    isLoading = false
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage =
                        "Unable to load books. Please check your internet connection and try again."
                )
            }
        }
    }

    // Add or remove a book from bookmarks.
    fun toggleBookmark(book: Book) {

        val bookKey = book.key.ifBlank {
            return
        }

        viewModelScope.launch {

            val alreadyBookmarked =
                repository.isBookBookmarked(bookKey)

            if (alreadyBookmarked) {

                repository.deleteBookmark(bookKey)

            } else {

                repository.insertBookmark(
                    BookBookmarkEntity(
                        bookKey = bookKey,
                        title = book.title,
                        authors = book.authors?.joinToString()
                            ?: "Unknown",
                        firstPublishYear = book.firstPublishYear,
                        coverId = book.coverId
                    )
                )
            }
        }
    }
}
