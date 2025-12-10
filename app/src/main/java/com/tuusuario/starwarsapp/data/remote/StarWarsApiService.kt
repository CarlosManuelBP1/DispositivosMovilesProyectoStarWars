package com.tuusuario.starwarsapp.data.remote

import com.tuusuario.starwarsapp.data.model.*
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface StarWarsApiService {
    @GET("people/")
    suspend fun getPeople(@Query("page") page: Int = 1): Response<PeopleResponse>

    @GET("people/{id}/")
    suspend fun getPerson(@Path("id") id: Int): Response<Person>

    @GET("films/")
    suspend fun getFilms(): Response<FilmsResponse>

    @GET("films/{id}/")
    suspend fun getFilm(@Path("id") id: Int): Response<Film>

    @GET("planets/")
    suspend fun getPlanets(@Query("page") page: Int = 1): Response<PlanetsResponse>

    @GET("planets/{id}/")
    suspend fun getPlanet(@Path("id") id: Int): Response<Planet>

    @GET("starships/")
    suspend fun getStarships(@Query("page") page: Int = 1): Response<StarshipsResponse>

    @GET("starships/{id}/")
    suspend fun getStarship(@Path("id") id: Int): Response<Starship>

    @GET("vehicles/")
    suspend fun getVehicles(@Query("page") page: Int = 1): Response<VehiclesResponse>

    @GET("vehicles/{id}/")
    suspend fun getVehicle(@Path("id") id: Int): Response<Vehicle>
}
