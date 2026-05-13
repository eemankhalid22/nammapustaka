package com.nammapustaka.app.ui.addbook

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.nammapustaka.app.databinding.ActivityAddBookBinding
import kotlinx.coroutines.launch

class AddBookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddBookBinding
    private val viewModel: AddBookViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Add New Book"

        binding.btnSaveBook.setOnClickListener {
            val title   = binding.etBookTitle.text.toString().trim()
            val author  = binding.etBookAuthor.text.toString().trim()
            val summary = binding.etBookSummary.text.toString().trim()

            when {
                title.isEmpty()   -> binding.tilTitle.error   = "Please enter book title"
                author.isEmpty()  -> binding.tilAuthor.error  = "Please enter author name"
                summary.isEmpty() -> binding.tilSummary.error = "Please enter a summary"
                else -> {
                    binding.tilTitle.error   = null
                    binding.tilAuthor.error  = null
                    binding.tilSummary.error = null
                    viewModel.saveBook(title, author, summary)
                }
            }
        }

        lifecycleScope.launch {
            viewModel.saveSuccess.collect { success ->
                if (success) {
                    Toast.makeText(
                        this@AddBookActivity,
                        "✅ Book added successfully!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
