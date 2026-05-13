package com.nammapustaka.app.ui.addbook

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.nammapustaka.app.data.db.AppDatabase
import com.nammapustaka.app.data.db.BookRepository
import com.nammapustaka.app.data.entity.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AddBookViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BookRepository

    private val _saveSuccess = MutableStateFlow(false)
    val saveSuccess: StateFlow<Boolean> = _saveSuccess

    init {
        val db = AppDatabase.getDatabase(application)
        repository = BookRepository(db.bookDao())
    }

    fun saveBook(title: String, author: String, summary: String) {
        viewModelScope.launch {
            val book = Book(
                title   = title.trim(),
                author  = author.trim(),
                summary = summary.trim()
            )
            repository.insertBook(book)
            _saveSuccess.value = true
        }
    }
}
