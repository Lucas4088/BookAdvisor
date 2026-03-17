package com.luk.bookadvisor.feature.search

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luk.bookadvisor.data.repository.BookRepository
import com.luk.bookadvisor.feature.search.model.BookSearchItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: BookRepository
) : ViewModel() {

    // 2. Expose 'uiState' so the Screen can find it
    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState
        .asStateFlow()

    init {
        // This will fetch books as soon as the ViewModel is created
        fetchInitialBooks()
    }

    private fun fetchInitialBooks() {
        // We can reuse the search logic or provide a default query
        onCriteriaChanged() // Or a specific default query like "Android"
    }

    fun onCriteriaChanged(title: String? = null) {
        viewModelScope.launch {
            // Start Loading
            _uiState.update { it.copy(isLoading = true) }

            try {
                val resultPage = repository.searchBooks(title, 0)
                Log.d("SearchViewModel", "Search results: $resultPage")

                _uiState.update { currentState ->
                    currentState.copy(
                        items = resultPage.content.map { BookSearchItem(it.id, it.smallThumbnailUrl, it.title) },
                        isLoading = false // Stop Loading
                    )
                }
            } catch (e: Exception) {
                Log.e("SearchViewModel", "Network error: ${e.message}", e)
                _uiState.update { currentState ->
                    currentState.copy(
                        isLoading = false,
                        items = emptyList() // Clear the list on error
                    )
                }
            }
        }
    }
}