
package com.example.a193251_drnorizal_lab1

import kotlinx.coroutines.flow.Flow

class QuizResultRepository(
    private val quizResultDao: QuizResultDao
) {

    val allQuizResults: Flow<List<QuizResultEntity>> =
        quizResultDao.getAllQuizResults()

    suspend fun insertQuizResult(result: QuizResultEntity) {
        quizResultDao.insertQuizResult(result)
    }

    suspend fun deleteAllQuizResults() {
        quizResultDao.deleteAllQuizResults()
    }
}
