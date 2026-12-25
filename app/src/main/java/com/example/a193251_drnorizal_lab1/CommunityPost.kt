
package com.example.a193251_drnorizal_lab1

data class CommunityPost(
    val id: String = "",
    val userName: String = "",
    val title: String = "",
    val content: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
