
package com.example.a193251_drnorizal_lab1

import kotlinx.coroutines.flow.Flow

class BookmarkRepository(
    private val bookBookmarkDao: BookBookmarkDao
) {

    val allBookmarks: Flow<List<BookBookmarkEntity>> =
        bookBookmarkDao.getAllBookmarks()

    suspend fun insertBookmark(book: BookBookmarkEntity) {
        bookBookmarkDao.insertBookmark(book)
    }

    suspend fun isBookBookmarked(bookKey: String): Boolean {
        return bookBookmarkDao.isBookBookmarked(bookKey)
    }

    suspend fun deleteBookmark(bookKey: String) {
        bookBookmarkDao.deleteBookmark(bookKey)
    }
}
