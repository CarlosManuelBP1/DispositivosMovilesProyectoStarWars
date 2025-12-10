package com.tuusuario.starwarsapp.data.repository

import com.tuusuario.starwarsapp.data.model.*
import com.tuusuario.starwarsapp.data.remote.RetrofitInstance
import retrofit2.Response

class StarWarsRepository {
    suspend fun getPeople(page: Int = 1): Response<PeopleResponse> {
        return RetrofitInstance.api.getPeople(page)
    }

    suspend fun getPerson(id: Int): Response<Person> {
        return RetrofitInstance.api.getPerson(id)
    }

    suspend fun getFilms(): Response<FilmsResponse> {
        return RetrofitInstance.api.getFilms()
    }

    suspend fun getFilm(id: Int): Response<Film> {
        return RetrofitInstance.api.getFilm(id)
    }

    suspend fun getPlanets(page: Int = 1): Response<PlanetsResponse> {
        return RetrofitInstance.api.getPlanets(page)
    }

    suspend fun getPlanet(id: Int): Response<Planet> {
        return RetrofitInstance.api.getPlanet(id)
    }

    suspend fun getStarships(page: Int = 1): Response<StarshipsResponse> {
        return RetrofitInstance.api.getStarships(page)
    }

    suspend fun getStarship(id: Int): Response<Starship> {
        return RetrofitInstance.api.getStarship(id)
    }

    suspend fun getVehicles(page: Int = 1): Response<VehiclesResponse> {
        return RetrofitInstance.api.getVehicles(page)
    }

    suspend fun getVehicle(id: Int): Response<Vehicle> {
        return RetrofitInstance.api.getVehicle(id)
    }
}
