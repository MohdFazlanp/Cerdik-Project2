
package com.example.a193251_drnorizal_lab1

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BookBookmarkDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(book: BookBookmarkEntity)

    @Query("SELECT * FROM book_bookmarks ORDER BY title ASC")
    fun getAllBookmarks(): Flow<List<BookBookmarkEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM book_bookmarks WHERE bookKey = :bookKey)")
    suspend fun isBookBookmarked(bookKey: String): Boolean

    @Query("DELETE FROM book_bookmarks WHERE bookKey = :bookKey")
    suspend fun deleteBookmark(bookKey: String)
}
