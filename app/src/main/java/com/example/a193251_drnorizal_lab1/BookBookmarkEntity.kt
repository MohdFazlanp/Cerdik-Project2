
package com.example.a193251_drnorizal_lab1

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "book_bookmarks")
data class BookBookmarkEntity(
    @PrimaryKey
    val bookKey: String,

    val title: String,
    val authors: String,
    val firstPublishYear: Int?,
    val coverId: Int?
)
