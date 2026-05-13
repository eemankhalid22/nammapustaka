package com.nammapustaka.app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.nammapustaka.app.data.dao.BookDao
import com.nammapustaka.app.data.entity.Book
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Book::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "namma_pustaka_database"
                )
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    CoroutineScope(Dispatchers.IO).launch {
                        populateDatabase(database.bookDao())
                    }
                }
            }
        }

        private suspend fun populateDatabase(bookDao: BookDao) {
            val sampleBooks = listOf(
                Book(
                    title = "Malgudi Days",
                    author = "R.K. Narayan",
                    summary = "A classic collection of short stories set in the fictional South Indian town of Malgudi. The stories follow various characters and their daily lives, showcasing the simplicity, humor, and warmth of Indian village life. Children will enjoy tales of Swami and his friends, their adventures, and the memorable characters they meet.",
                    isHardcoded = true
                ),
                Book(
                    title = "Swami and Friends",
                    author = "R.K. Narayan",
                    summary = "The story follows young Swaminathan, known as Swami, and his group of friends growing up in the fictional town of Malgudi. The book captures the innocent adventures, school life, and friendships of children in early 20th century India. A delightful story about childhood, friendship, and growing up.",
                    isHardcoded = true
                ),
                Book(
                    title = "Panchatantra Stories",
                    author = "Vishnu Sharma",
                    summary = "The Panchatantra is an ancient collection of Indian animal fables and stories. Written around 200 BCE, these tales use animals as characters to teach children important life lessons about wisdom, friendship, and moral values. Each story ends with a practical lesson that children can apply in their daily lives.",
                    isHardcoded = true
                ),
                Book(
                    title = "The Blue Umbrella",
                    author = "Ruskin Bond",
                    summary = "A heartwarming story about a young girl named Binya who lives in the Himalayan hills. She trades her precious leopard claw necklace for a beautiful blue umbrella that becomes the envy of the entire village. The story teaches children about generosity, kindness, and the true meaning of happiness.",
                    isHardcoded = true
                ),
                Book(
                    title = "Gopal and the Hilsa Fish",
                    author = "Traditional Bengali Folktale",
                    summary = "A funny and clever story about Gopal, the court jester of King Krishna Chandra, who is challenged to buy a huge hilsa fish from the market without anyone talking to him about it. Gopal uses his wit and creativity to accomplish this impossible task in the most hilarious way possible.",
                    isHardcoded = true
                ),
                Book(
                    title = "Akbar and Birbal Stories",
                    author = "Traditional Indian Tales",
                    summary = "A beloved collection of stories about the witty minister Birbal and his wise Emperor Akbar. These stories showcase Birbal's cleverness, quick thinking, and humor as he solves difficult problems and puzzles posed by the Emperor and the royal court. A great read for children who love brain teasers and clever solutions.",
                    isHardcoded = true
                ),
                Book(
                    title = "Tenali Rama Stories",
                    author = "Traditional Telugu Folktales",
                    summary = "Tales of Tenali Ramakrishna, the court poet and jester of King Krishnadevaraya of the Vijayanagara Empire. Known for his sharp wit, intelligence, and humor, Tenali Rama always found creative solutions to complex problems. These stories from South India are enjoyed by children across generations.",
                    isHardcoded = true
                ),
                Book(
                    title = "Jataka Tales",
                    author = "Buddhist Tradition",
                    summary = "The Jataka Tales are a collection of stories about the previous lives of the Buddha. These ancient stories feature animals, kings, and common people facing moral dilemmas. Each story teaches important values like compassion, honesty, courage, and wisdom. Perfect for young readers learning about good values.",
                    isHardcoded = true
                )
            )
            bookDao.insertAll(sampleBooks)
        }
    }
}
