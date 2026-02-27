package com.example.bookshelf.fake

import com.example.bookshelf.data.BookRepository
import com.example.bookshelf.model.BookResponse

class FakeNetworkBooksRepository: BookRepository {
    override suspend fun getBooksData(): BookResponse {
        return FakeDataSource.bookResponse
    }
}