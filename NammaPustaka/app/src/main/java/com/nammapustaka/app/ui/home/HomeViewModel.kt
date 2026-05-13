package com.nammapustaka.app.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.nammapustaka.app.data.db.AppDatabase
import com.nammapustaka.app.data.db.BookRepository
import com.nammapustaka.app.data.entity.Book
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: BookRepository
    private val _books = MutableStateFlow<List<Book>>(emptyList())
    val books: StateFlow<List<Book>> = _books

    private val _searchQuery = MutableStateFlow("")

    init {
        val db = AppDatabase.getDatabase(application)
        repository = BookRepository(db.bookDao())
        loadBooks()
    }

    private fun loadBooks() {
        viewModelScope.launch {
            _searchQuery.collectLatest { query ->
                if (query.isBlank()) {
                    repository.getAllBooks().collectLatest { list ->
                        _books.value = list
                    }
                } else {
                    repository.searchBooks(query).collectLatest { list ->
                        _books.value = list
                    }
                }
            }
        }
    }

    fun search(query: String) {
        _searchQuery.value = query
    }
}
