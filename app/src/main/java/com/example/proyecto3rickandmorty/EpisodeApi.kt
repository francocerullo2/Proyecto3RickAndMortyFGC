package com.example.proyecto3rickandmorty

data class EpisodeApi(
    val id: Int,
    val name: String,
    val episode: String,
    val air_date: String,
    val characters: List<String>
)
