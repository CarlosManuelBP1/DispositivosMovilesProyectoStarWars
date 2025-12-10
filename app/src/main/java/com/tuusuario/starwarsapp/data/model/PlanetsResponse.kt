package com.tuusuario.starwarsapp.data.model

data class PlanetsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Planet>
)
