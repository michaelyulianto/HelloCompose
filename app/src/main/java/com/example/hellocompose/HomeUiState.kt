package com.example.hellocompose

data class HomeUiState(
    val query: String = "",
    val articles: List<Article> = emptyList()
)
