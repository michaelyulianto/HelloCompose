package com.example.hellocompose

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HomeViewModel(
    private val repository: FakeArticleRepository = FakeArticleRepository()
) : ViewModel() {

    private val allArticles = repository.getArticles()

    private val _uiState = MutableStateFlow(
        HomeUiState(articles = allArticles)
    )
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun onQueryChange(query: String) {
        val filteredArticles = if (query.isBlank()) {
            allArticles
        } else {
            allArticles.filter { article ->
                article.title.contains(query, ignoreCase = true) ||
                    article.description.contains(query, ignoreCase = true)
            }
        }

        _uiState.update {
            it.copy(
                query = query,
                articles = filteredArticles
            )
        }
    }
}
