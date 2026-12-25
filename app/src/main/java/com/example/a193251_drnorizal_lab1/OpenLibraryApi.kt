
package com.example.a193251_drnorizal_lab1

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface OpenLibraryApi {

    @GET("search.json")
    suspend fun searchBooks(
        @Query("q") query: String,
        @Query("fields")
        fields: String = "key,title,author_name,first_publish_year,cover_i",
        @Query("limit") limit: Int = 20
    ): BookSearchResponse
}

object RetrofitClient {

    private const val BASE_URL =
        "https://openlibrary.org/"

    val api: OpenLibraryApi by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(OpenLibraryApi::class.java)
    }
}
