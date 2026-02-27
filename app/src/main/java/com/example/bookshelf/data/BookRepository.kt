package com.example.bookshelf.data

import com.example.bookshelf.model.Book
import com.example.bookshelf.model.BookResponse
import com.example.bookshelf.network.BooksApiService

interface BookRepository {
    suspend fun getBooksData(): BookResponse
}

class NetworkBookRepository(
    private val booksApiService: BooksApiService
) : BookRepository {
    override suspend fun getBooksData(): BookResponse = booksApiService.bookSearch("computer programming")
}