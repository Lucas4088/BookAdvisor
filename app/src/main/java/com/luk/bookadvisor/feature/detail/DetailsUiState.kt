package com.luk.bookadvisor.feature.detail

import com.luk.bookadvisor.data.remote.dto.BookDetailsDto

data class DetailsUiState(
    val bookId: String? = null,
    val bookDetails: BookDetailsDto? = null,
    val isLoading: Boolean = false
)
