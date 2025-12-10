package com.tuusuario.starwarsapp.data.model

data class FilmsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Film>
)
