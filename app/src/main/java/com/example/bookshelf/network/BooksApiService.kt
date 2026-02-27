package com.example.bookshelf.network

import com.example.bookshelf.model.BookResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface BooksApiService {
    @GET("volumes")
    suspend fun bookSearch(@Query("q") searchQuery: String): BookResponse
}