package com.nammapustaka.app.ui.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.ai.client.generativeai.GenerativeModel
import com.nammapustaka.app.util.Constants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class BookDetailViewModel(application: Application) : AndroidViewModel(application) {

    private val _kannadaSummary = MutableStateFlow<String>("")
    val kannadaSummary: StateFlow<String> = _kannadaSummary

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun generateKannadaSummary(summary: String) {
        if (Constants.GEMINI_API_KEY == "API_KEY_HERE") {
            _error.value = "⚠️ Please add your Gemini API key in Constants.kt\n\nGet free key at: https://aistudio.google.com/"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            _kannadaSummary.value = ""

            try {
                val model = GenerativeModel(
                    modelName = Constants.GEMINI_MODEL,
                    apiKey    = Constants.GEMINI_API_KEY
                )

                val prompt = "Translate this children's book summary into simple Kannada for rural school students: $summary"
                val response = model.generateContent(prompt)
                _kannadaSummary.value = response.text ?: "No response received."
            } catch (e: Exception) {
                _error.value = "Error: ${e.localizedMessage ?: "Something went wrong. Please check your API key and internet connection."}"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
