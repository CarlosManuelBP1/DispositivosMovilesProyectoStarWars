package com.tuusuario.starwarsapp.data.model

data class StarshipsResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Starship>
)
