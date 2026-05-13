package com.nammapustaka.app.ui.detail

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.nammapustaka.app.databinding.ActivityBookDetailBinding
import com.nammapustaka.app.util.Constants
import kotlinx.coroutines.launch

class BookDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBookDetailBinding
    private val viewModel: BookDetailViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Book Details"

        val title   = intent.getStringExtra(Constants.EXTRA_BOOK_TITLE)   ?: ""
        val author  = intent.getStringExtra(Constants.EXTRA_BOOK_AUTHOR)  ?: ""
        val summary = intent.getStringExtra(Constants.EXTRA_BOOK_SUMMARY) ?: ""

        binding.tvDetailTitle.text   = title
        binding.tvDetailAuthor.text  = "✍️  $author"
        binding.tvDetailSummary.text = summary

        binding.btnGenerateKannada.setOnClickListener {
            viewModel.generateKannadaSummary(summary)
        }

        observeViewModel()
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.isLoading.collect { loading ->
                if (loading) {
                    binding.progressBar.visibility      = View.VISIBLE
                    binding.btnGenerateKannada.isEnabled = false
                    binding.btnGenerateKannada.text     = "Generating…"
                    binding.cardKannada.visibility      = View.GONE
                } else {
                    binding.progressBar.visibility      = View.GONE
                    binding.btnGenerateKannada.isEnabled = true
                    binding.btnGenerateKannada.text     = "🌟 Generate Kannada Summary"
                }
            }
        }

        lifecycleScope.launch {
            viewModel.kannadaSummary.collect { text ->
                if (text.isNotBlank()) {
                    binding.cardKannada.visibility = View.VISIBLE
                    binding.tvKannadaSummary.text  = text
                    binding.tvErrorMessage.visibility = View.GONE
                }
            }
        }

        lifecycleScope.launch {
            viewModel.error.collect { errorMsg ->
                if (!errorMsg.isNullOrBlank()) {
                    binding.cardKannada.visibility    = View.VISIBLE
                    binding.tvKannadaSummary.text     = ""
                    binding.tvErrorMessage.visibility = View.VISIBLE
                    binding.tvErrorMessage.text       = errorMsg
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
