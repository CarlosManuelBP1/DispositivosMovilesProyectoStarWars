package com.tuusuario.starwarsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuusuario.starwarsapp.data.model.Person
import com.tuusuario.starwarsapp.data.repository.StarWarsRepository
import com.tuusuario.starwarsapp.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PeopleViewModel(private val repository: StarWarsRepository = StarWarsRepository()): ViewModel() {

    private val _peopleState = MutableStateFlow<NetworkResult<List<Person>>>(NetworkResult.Loading)
    val peopleState: StateFlow<NetworkResult<List<Person>>> = _peopleState

    init {
        fetchPeople()
    }

    fun fetchPeople(page: Int = 1) {
        _peopleState.value = NetworkResult.Loading
        viewModelScope.launch {
            try {
                val response = repository.getPeople(page)
                if (response.isSuccessful) {
                    val body = response.body()
                    _peopleState.value = NetworkResult.Success(body?.results ?: emptyList())
                } else {
                    _peopleState.value = NetworkResult.Error("Error: ${response.code()}")
                }
            } catch (e: Exception) {
                _peopleState.value = NetworkResult.Error(e.localizedMessage ?: "Error desconocido")
            }
        }
    }

    fun getPersonIdFromUrl(url: String): Int? {
        return url.trimEnd('/').split('/').lastOrNull()?.toIntOrNull()
    }
}
