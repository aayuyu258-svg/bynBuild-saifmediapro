package com.example.savedapp.model

data class SavedItem(
    val id: Int,
    val title: String,
    val authorName: String,
    val authorAvatarUrl: String,
    val imageUrl: String,
    val pageCount: Int? = null,
    val duration: String? = null,
    val category: String
)
