package com.luk.bookadvisor.feature.search

import com.luk.bookadvisor.feature.search.model.BookSearchItem

/*
Odpowiada na pytanie:

„Jak ten ekran MA TERAZ wyglądać?”
 */
data class SearchUiState(
    val query: String = "",
    val items: List<BookSearchItem> = emptyList(),
    val isLoading: Boolean = false
)