package com.example.bookshelf.model

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonIgnoreUnknownKeys

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonIgnoreUnknownKeys
data class ImageLinks(
    val thumbnail: String
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonIgnoreUnknownKeys
data class VolumeInfo(
    val title: String,
    val description: String? = null,
    val imageLinks: ImageLinks? = null
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonIgnoreUnknownKeys
data class Book(
    val id: String,
    val volumeInfo: VolumeInfo
)

@Serializable
data class BookResponse(
    val kind: String,
    val totalItems: Long,
    val items: List<Book>? = null
)