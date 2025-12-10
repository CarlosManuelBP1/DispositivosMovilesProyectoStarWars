package com.tuusuario.starwarsapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tuusuario.starwarsapp.viewmodel.PeopleViewModel
import com.tuusuario.starwarsapp.utils.NetworkResult

import androidx.lifecycle.viewmodel.compose.viewModel // Asegúrate de tener este import

@Composable
fun PeopleListScreen(
    onPersonClick: (Int) -> Unit,

    viewModel: PeopleViewModel = viewModel()
) {
    val state by viewModel.peopleState.collectAsState()

    when (state) {
        is NetworkResult.Loading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        is NetworkResult.Error -> {
            val message = (state as NetworkResult.Error).message
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = "Error: $message")
            }
        }
        is NetworkResult.Success -> {
            val people = (state as NetworkResult.Success<List<com.tuusuario.starwarsapp.data.model.Person>>).data
            LazyColumn(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                items(people) { person ->
                    val id = viewModel.getPersonIdFromUrl(person.url) ?: 0
                    Row(modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPersonClick(id) }
                        .padding(12.dp)) {
                        Column {
                            Text(text = person.name, style = MaterialTheme.typography.subtitle1)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Gender: ${person.gender}")
                        }
                    }
                }
            }
        }
    }
}
