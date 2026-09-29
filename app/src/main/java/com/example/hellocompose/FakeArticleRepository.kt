package com.example.hellocompose

class FakeArticleRepository {
    private val articles = listOf(
        Article(1, "Belajar Jetpack Compose", "Mengenal dasar UI declarative dengan Jetpack Compose."),
        Article(2, "State di Compose", "Memahami state dan recomposition pada aplikasi Compose."),
        Article(3, "Navigation Compose", "Membuat aplikasi multi-screen dengan Navigation Compose."),
        Article(4, "ViewModel Android", "Memisahkan state dan logic dari tampilan UI."),
        Article(5, "Material 3", "Membangun tampilan aplikasi menggunakan komponen Material 3."),
        Article(6, "Kotlin untuk Android", "Dasar Kotlin yang sering digunakan dalam pengembangan Android.")
    )

    fun getArticles(): List<Article> = articles
}
