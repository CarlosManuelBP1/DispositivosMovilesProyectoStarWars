package com.tuusuario.starwarsapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tuusuario.starwarsapp.data.repository.StarWarsRepository
import kotlinx.coroutines.launch

@Composable
fun FilmsListScreen(onFilmClick: (Int) -> Unit, repository: StarWarsRepository = StarWarsRepository()) {
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var films by remember { mutableStateOf<List<com.tuusuario.starwarsapp.data.model.Film>>(emptyList()) }

    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) {
        scope.launch {
            try {
                val response = repository.getFilms()
                if (response.isSuccessful) {
                    films = response.body()?.results ?: emptyList()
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
        else -> {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                items(films) { film ->
                    val id = film.url.trimEnd('/').split('/').lastOrNull()?.toIntOrNull() ?: 0
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onFilmClick(id) }
                        .padding(12.dp)) {
                        Column {
                            Text(text = film.title, style = MaterialTheme.typography.subtitle1)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Release: ${film.release_date}")
                        }
                    }
                }
            }
        }
    }
}
