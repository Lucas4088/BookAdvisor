package com.luk.bookadvisor.data.remote

import com.luk.bookadvisor.data.remote.dto.BookDetailsDto
import com.luk.bookadvisor.data.remote.dto.BookSearchCriteria
import com.luk.bookadvisor.data.remote.dto.BookSearchResponse
import com.luk.bookadvisor.data.remote.dto.Page
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface BookApiService {

    @POST("/api/book")
    suspend fun search(
        @Body criteria: BookSearchCriteria,
        @Query("pageSize") pageSize: Int,
        @Query("pageNumber") pageNumber: Int
    ): Page<BookSearchResponse>

    @GET("/api/book/{id}")
    suspend fun getById(
        @Path("id") id: String
    ): BookDetailsDto?
}