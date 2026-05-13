package com.akshara.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.akshara.data.dao.AksharaDao
import com.akshara.data.model.*
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        Subject::class,
        Chapter::class,
        Question::class,
        QuizResult::class,
        UserProgress::class
    ],
    version = 6,
    exportSchema = false
)
abstract class AksharaDatabase : RoomDatabase() {

    abstract fun aksharaDao(): AksharaDao

    companion object {
        @Volatile
        private var INSTANCE: AksharaDatabase? = null

        fun getDatabase(context: Context): AksharaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AksharaDatabase::class.java,
                    "akshara_deepa_database"
                )
                // In production, we would use .createFromAsset("database/akshara.db") 
                // to pre-populate the DB with syllabus and questions.
                .addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        insertData()
                    }

                    override fun onOpen(db: SupportSQLiteDatabase) {
                        super.onOpen(db)
                        // Also check on open, in case destructive migration wiped it
                        insertData()
                    }

                    private fun insertData() {
                        CoroutineScope(Dispatchers.IO).launch {
                            INSTANCE?.let { database ->
                                val dao = database.aksharaDao()
                                val subjects = dao.getAllSubjectsSync()
                                if (subjects.isEmpty()) {
                                    DummyDataGenerator.getSubjects().forEach { dao.insertSubject(it) }
                                    DummyDataGenerator.getChapters().forEach { dao.insertChapter(it) }
                                    DummyDataGenerator.getQuestions().forEach { dao.insertQuestion(it) }
                                }
                            }
                        }
                    }
                })
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
