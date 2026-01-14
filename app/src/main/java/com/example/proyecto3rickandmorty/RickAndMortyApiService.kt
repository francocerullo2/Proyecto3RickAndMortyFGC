package com.example.proyecto3rickandmorty

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path

interface RickAndMortyApiService {

    @GET("episode")
    fun getEpisodes(): Call<EpisodeApiResponse>

    @GET("character/{id}")
    fun getCharacter(@Path("id") id: Int): Call<CharacterApi>
}
