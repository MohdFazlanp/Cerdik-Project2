
package com.example.a193251_drnorizal_lab1

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val database = CerdikDatabase.getDatabase(application)
    private val repository = QuizResultRepository(database.quizResultDao())

    private val _userData = MutableStateFlow(UserData())
    val userData: StateFlow<UserData> = _userData.asStateFlow()

    init {
        // Load previously saved quiz results from Room.
        viewModelScope.launch {
            repository.allQuizResults.collect { results ->
                _userData.value = _userData.value.copy(
                    quizResults = results.map { result ->
                        QuizResult(
                            subject = result.subject,
                            score = result.score,
                            totalQuestions = result.totalQuestions
                        )
                    }
                )
            }
        }
    }

    // Update student name.
    fun updateUserName(name: String) {
        _userData.value = _userData.value.copy(
            userName = name
        )
    }

    // Update favourite subject.
    fun updateSelectedSubject(subject: String) {
        _userData.value = _userData.value.copy(
            selectedSubject = subject
        )
    }

    // Update selected quiz subject.
    fun updateSelectedQuizSubject(subject: String) {
        _userData.value = _userData.value.copy(
            selectedQuizSubject = subject
        )
    }

    // Save completed quiz result in Room.
    fun addQuizResult(
        subject: String,
        score: Int,
        totalQuestions: Int
    ) {
        val newResult = QuizResult(
            subject = subject,
            score = score,
            totalQuestions = totalQuestions
        )

        // Update the UI immediately.
        _userData.value = _userData.value.copy(
            quizResults = _userData.value.quizResults + newResult
        )

        // Save the result permanently in Room.
        viewModelScope.launch {
            repository.insertQuizResult(
                QuizResultEntity(
                    subject = subject,
                    score = score,
                    totalQuestions = totalQuestions
                )
            )
        }
    }
}
