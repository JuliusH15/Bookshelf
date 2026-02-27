package com.example.bookshelf

import com.example.bookshelf.data.NetworkBookRepository
import com.example.bookshelf.fake.FakeBooksApiService
import com.example.bookshelf.fake.FakeDataSource
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals

class NetworkBooksRepositoryTest {
    @Test
    fun networkBooksRepository_getBooksData_verifyBookList() =
        runTest {
            val repository = NetworkBookRepository(
                booksApiService = FakeBooksApiService()
            )
            assertEquals(
                expected = FakeDataSource.bookResponse,
                actual = repository.getBooksData()
            )
        }
}