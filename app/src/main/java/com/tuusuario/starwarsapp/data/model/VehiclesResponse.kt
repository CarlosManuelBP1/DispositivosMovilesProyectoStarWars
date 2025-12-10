package com.tuusuario.starwarsapp.data.model

data class VehiclesResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Vehicle>
)
