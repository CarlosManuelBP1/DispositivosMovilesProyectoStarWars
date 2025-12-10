package com.tuusuario.starwarsapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tuusuario.starwarsapp.data.repository.StarWarsRepository
import kotlinx.coroutines.launch

@Composable
fun FilmDetailScreen(filmId: Int, repository: StarWarsRepository = StarWarsRepository()) {
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var film by remember { mutableStateOf<com.tuusuario.starwarsapp.data.model.Film?>(null) }

    val scope = rememberCoroutineScope()
    LaunchedEffect(filmId) {
        scope.launch {
            try {
                val response = repository.getFilm(filmId)
                if (response.isSuccessful) {
                    film = response.body()
                } else {
                    error = "Error: ${response.code()}"
                }
            } catch (e: Exception) {
                error = e.localizedMessage
            } finally {
                loading = false
            }
        }
    }

    when {
        loading -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        error != null -> Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text(text = "Error: $error") }
        film != null -> {
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)) {
                Text(text = film!!.title)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Director: ${film!!.director}")
                Text(text = "Producer: ${film!!.producer}")
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Opening crawl:")
                Text(text = film!!.opening_crawl)
            }
        }
    }
}
