package com.nammapustaka.app.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.nammapustaka.app.R
import com.nammapustaka.app.adapter.BookAdapter
import com.nammapustaka.app.databinding.ActivityMainBinding
import com.nammapustaka.app.ui.addbook.AddBookActivity
import com.nammapustaka.app.ui.detail.BookDetailActivity
import com.nammapustaka.app.ui.scanner.QrScannerActivity
import com.nammapustaka.app.util.Constants
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: HomeViewModel by viewModels()
    private lateinit var bookAdapter: BookAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "NammaPustaka"

        setupRecyclerView()
        observeBooks()
        setupFab()
    }

    private fun setupRecyclerView() {
        bookAdapter = BookAdapter { book ->
            val intent = Intent(this, BookDetailActivity::class.java).apply {
                putExtra(Constants.EXTRA_BOOK_ID,      book.id)
                putExtra(Constants.EXTRA_BOOK_TITLE,   book.title)
                putExtra(Constants.EXTRA_BOOK_AUTHOR,  book.author)
                putExtra(Constants.EXTRA_BOOK_SUMMARY, book.summary)
            }
            startActivity(intent)
        }

        binding.recyclerViewBooks.apply {
            adapter      = bookAdapter
            layoutManager = GridLayoutManager(this@MainActivity, 2)
            setHasFixedSize(true)
        }
    }

    private fun observeBooks() {
        lifecycleScope.launch {
            viewModel.books.collect { books ->
                bookAdapter.submitList(books)
                binding.tvEmptyState.visibility =
                    if (books.isEmpty()) android.view.View.VISIBLE
                    else android.view.View.GONE
            }
        }
    }

    private fun setupFab() {
        binding.fabAddBook.setOnClickListener {
            startActivity(Intent(this, AddBookActivity::class.java))
        }
        binding.fabScanQr.setOnClickListener {
            startActivity(Intent(this, QrScannerActivity::class.java))
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)

        val searchItem   = menu.findItem(R.id.action_search)
        val searchView   = searchItem.actionView as SearchView
        searchView.queryHint = "Search by title or author..."

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                viewModel.search(query.orEmpty())
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.search(newText.orEmpty())
                return true
            }
        })

        searchItem.setOnActionExpandListener(object : MenuItem.OnActionExpandListener {
            override fun onMenuItemActionExpand(item: MenuItem) = true
            override fun onMenuItemActionCollapse(item: MenuItem): Boolean {
                viewModel.search("")
                return true
            }
        })

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_scanner -> {
                startActivity(Intent(this, QrScannerActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
