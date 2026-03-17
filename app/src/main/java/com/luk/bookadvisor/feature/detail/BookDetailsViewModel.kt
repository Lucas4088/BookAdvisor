package com.luk.bookadvisor.feature.detail

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luk.bookadvisor.data.repository.BookRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookDetailsViewModel @Inject constructor(
    private val repository: BookRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailsUiState())
    val uiState: StateFlow<DetailsUiState> = _uiState.asStateFlow()

    fun loadDetails(id: String) {
        _uiState.update { it.copy(bookId = id, isLoading = true) }
        viewModelScope.launch {
            try {
                val details = repository.getById(id)
                _uiState.update { it.copy(bookDetails = details, isLoading = false) }
            }  catch (e: Exception) {
                Log.e("BookDetailViewModel", "Error loading details", e)
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}
