
package com.example.a193251_drnorizal_lab1

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        QuizResultEntity::class,
        BookBookmarkEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CerdikDatabase : RoomDatabase() {

    abstract fun quizResultDao(): QuizResultDao

    abstract fun bookBookmarkDao(): BookBookmarkDao

    companion object {

        @Volatile
        private var INSTANCE: CerdikDatabase? = null

        fun getDatabase(context: Context): CerdikDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CerdikDatabase::class.java,
                    "cerdik_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}
