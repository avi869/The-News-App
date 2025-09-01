package com.example.thenewsapp.models

data class NewsResponce(
    val articles: MutableList<Article>,
    val status: String,
    val totalResults: Int
)