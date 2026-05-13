package com.nammapustaka.app.data.db

import com.nammapustaka.app.data.dao.BookDao
import com.nammapustaka.app.data.entity.Book
import kotlinx.coroutines.flow.Flow

class BookRepository(private val bookDao: BookDao) {

    fun getAllBooks(): Flow<List<Book>> = bookDao.getAllBooks()

    fun searchBooks(query: String): Flow<List<Book>> =
        bookDao.searchBooks("%$query%")

    suspend fun insertBook(book: Book) = bookDao.insertBook(book)

    suspend fun deleteBook(book: Book) = bookDao.deleteBook(book)

    suspend fun getBookCount(): Int = bookDao.getBookCount()
}
