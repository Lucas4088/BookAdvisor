package com.luk.bookadvisor.data.remote.dto

import com.google.gson.annotations.SerializedName

data class Page<T>(
    @SerializedName("size")
    val size: Int,
    @SerializedName("totalElements")
    val totalElements: Long,
    @SerializedName("totalPages")
    val totalPages: Int,
    @SerializedName("content")
    val content: List<T>
)