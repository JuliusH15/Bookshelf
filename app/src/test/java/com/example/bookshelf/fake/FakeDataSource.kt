package com.example.bookshelf.fake

import com.example.bookshelf.model.Book
import com.example.bookshelf.model.BookResponse
import com.example.bookshelf.model.ImageLinks
import com.example.bookshelf.model.VolumeInfo

object FakeDataSource {
    private const val kind = "books#volumes"
    private const val totalItems = 2L
    private const val idOne = "img_1"
    private const val idTwo = "img_2"
    private const val titleOne = "title_1"
    private const val descriptionOne = "description_1"
    private const val thumbnailOne = "thumbnail_1"
    private const val titleTwo = "title_2"
    private const val descriptionTwo = "description_2"
    private const val thumbnailTwo = "thumbnail_2"

    private val volumeInfoOne = VolumeInfo(
        title = titleOne,
        description = descriptionOne,
        imageLinks = ImageLinks(thumbnail = thumbnailOne)
    )

    private val volumeInfoTwo = VolumeInfo(
        title = titleTwo,
        description = descriptionTwo,
        imageLinks = ImageLinks(thumbnail = thumbnailTwo)
    )
    private val bookList = listOf(
        Book(
            id = idOne,
            volumeInfo = volumeInfoOne
        ),
        Book(
            id = idTwo,
            volumeInfo = volumeInfoTwo
        )
    )

    val bookResponse = BookResponse(
        kind = kind,
        totalItems = totalItems,
        items = bookList
    )
}