package com.luk.bookadvisor.data.remote.dto

import com.google.gson.annotations.SerializedName

data class BookSearchResponse(
    @SerializedName("id")
    val id: String,
    @SerializedName("title")
    val title: String,
    val smallThumbnailUrl: String?
)

data class BookSearchCriteria(
    val title: String?,
)

data class BookDetailsDto(
    val bookId: String? = null,
    val title: String,
    val publishedYear: Int,
    val description: String?,
    val publishingYear: Int,
    val pageCount: Int?,
    val smallThumbnailUrl: String?,
    val thumbnailUrl: String?
)