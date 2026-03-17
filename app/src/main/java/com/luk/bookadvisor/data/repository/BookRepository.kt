package com.luk.bookadvisor.data.repository

import com.luk.bookadvisor.data.remote.BookApiService
import com.luk.bookadvisor.data.remote.dto.BookDetailsDto
import com.luk.bookadvisor.data.remote.dto.BookSearchCriteria
import com.luk.bookadvisor.data.remote.dto.BookSearchResponse
import com.luk.bookadvisor.data.remote.dto.Page
import javax.inject.Inject

class BookRepository @Inject constructor(
    private val apiService: BookApiService
) {
    suspend fun searchBooks(title: String?, page: Int): Page<BookSearchResponse> {
        val criteria = BookSearchCriteria(title = title)
        return apiService.search(
            criteria = criteria,
            pageSize = 20,
            pageNumber = page
        )
    }

    suspend fun getById(id: String): BookDetailsDto? {
        return apiService.getById(id)
    }
}

