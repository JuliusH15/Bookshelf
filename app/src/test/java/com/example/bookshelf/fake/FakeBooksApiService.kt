package com.example.bookshelf.fake

import com.example.bookshelf.model.BookResponse
import com.example.bookshelf.network.BooksApiService

class FakeBooksApiService: BooksApiService {
    override suspend fun bookSearch(searchQuery: String): BookResponse {
        return FakeDataSource.bookResponse
    }
}