
package com.example.a193251_drnorizal_lab1

import com.google.gson.annotations.SerializedName

data class BookSearchResponse(
    @SerializedName("num_found")
    val numFound: Int = 0,

    @SerializedName("docs")
    val books: List<Book> = emptyList()
)

data class Book(
    @SerializedName("key")
    val key: String = "",

    @SerializedName("title")
    val title: String = "Unknown Title",

    @SerializedName("author_name")
    val authors: List<String>? = null,

    @SerializedName("first_publish_year")
    val firstPublishYear: Int? = null,

    @SerializedName("cover_i")
    val coverId: Int? = null
)
