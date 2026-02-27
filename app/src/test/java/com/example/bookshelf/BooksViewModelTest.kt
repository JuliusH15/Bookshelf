package com.example.bookshelf

import com.example.bookshelf.fake.FakeDataSource
import com.example.bookshelf.fake.FakeNetworkBooksRepository
import com.example.bookshelf.rules.TestDispatcherRule
import com.example.bookshelf.ui.screens.BooksUiState
import com.example.bookshelf.ui.screens.BooksViewModel
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertEquals

class BooksViewModelTest {
    @get:Rule
    val testDispatcher = TestDispatcherRule()

    @Test
    fun booksViewModel_getBooksData_verifyBooksUiStateSuccess() =
        runTest {
            val booksViewModel = BooksViewModel(
                bookRepository = FakeNetworkBooksRepository()
            )
            assertEquals(
                expected = BooksUiState.Success(FakeDataSource.bookResponse),
                actual = booksViewModel.booksUiState
            )
        }
}