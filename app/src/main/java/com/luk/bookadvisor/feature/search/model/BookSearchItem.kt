package com.luk.bookadvisor.feature.search.model

data class BookSearchItem(
    val id: String,
    val smallThumbnail: String? = null,
    val bookTitle: String
)