
package com.example.a193251_drnorizal_lab1

data class UserData(
    val userName: String = "",
    val selectedSubject: String = "",
    val quizResults: List<QuizResult> = emptyList(),
    val selectedQuizSubject: String = ""
)

data class QuizResult(
    val subject: String,
    val score: Int,
    val totalQuestions: Int
)
