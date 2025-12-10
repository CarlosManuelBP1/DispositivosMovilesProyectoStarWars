package com.tuusuario.starwarsapp.ui.screens

import androidx.compose.foundation.layout.*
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
fun PersonDetailScreen(personId: Int, repository: StarWarsRepository = StarWarsRepository()) {
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var person by remember { mutableStateOf<com.tuusuario.starwarsapp.data.model.Person?>(null) }

    val scope = rememberCoroutineScope()
    LaunchedEffect(personId) {
        loading = true
        scope.launch {
            try {
                val response = repository.getPerson(personId)
                if (response.isSuccessful) {
                    person = response.body()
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
        person != null -> {
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)) {
                Text(text = person!!.name, style = MaterialTheme.typography.h5)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Height: ${person!!.height}")
                Text(text = "Mass: ${person!!.mass}")
                Text(text = "Gender: ${person!!.gender}")
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = "Films:")
                person!!.films.forEach { filmUrl ->
                    Text(text = filmUrl)
                }
            }
        }
    }
}
