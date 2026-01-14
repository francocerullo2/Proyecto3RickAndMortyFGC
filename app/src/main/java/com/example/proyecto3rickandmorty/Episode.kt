package com.example.proyecto3rickandmorty

data class Episode(
    val name: String = "",
    val episode: String = "",
    val air_date: String = "",
    val characters: List<String> = emptyList(),
    val viewed: Boolean = false
)
