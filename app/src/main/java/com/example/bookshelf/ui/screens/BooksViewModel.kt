package com.example.bookshelf.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.bookshelf.BooksApplication
import com.example.bookshelf.data.BookRepository
import com.example.bookshelf.model.BookResponse
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

/**
 * UI state for the Home screen
 */
sealed interface BooksUiState {
    data class Success(val books: BookResponse) : BooksUiState
    object Error : BooksUiState
    object Loading : BooksUiState
}

class BooksViewModel(private val bookRepository: BookRepository) : ViewModel() {
    /** The mutable State that stores the status of the most recent request */
    var booksUiState: BooksUiState by mutableStateOf(BooksUiState.Loading)
        private set

    /**
     * Call getBooksData() on init so we can display status immediately.
     */
    init {
        getBooksData()
    }

    /**
     * Gets book information from the Books API Retrofit service and updates the
     * [BookResponse] [List] [MutableList].
     */
    fun getBooksData() {
        viewModelScope.launch {
            booksUiState = BooksUiState.Loading
            booksUiState = try {
                BooksUiState.Success(bookRepository.getBooksData())
            } catch(e: IOException) {
                BooksUiState.Error
            } catch(e: HttpException) {
                BooksUiState.Error
            }
        }
    }

    /**
     * Factory for [BooksViewModel] that takes [BookRepository] as a dependency
     */
    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as BooksApplication)
                val bookRepository = application.container.bookRepository
                BooksViewModel(bookRepository = bookRepository)
            }
        }
    }
}
