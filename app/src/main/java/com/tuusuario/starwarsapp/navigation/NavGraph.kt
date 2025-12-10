package com.tuusuario.starwarsapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tuusuario.starwarsapp.ui.screens.HomeScreen
import com.tuusuario.starwarsapp.ui.screens.PeopleListScreen
import com.tuusuario.starwarsapp.ui.screens.PersonDetailScreen
import com.tuusuario.starwarsapp.ui.screens.FilmsListScreen
import com.tuusuario.starwarsapp.ui.screens.FilmDetailScreen
import com.tuusuario.starwarsapp.ui.screens.PlanetsListScreen

object Routes {
    const val HOME = "home"
    const val PEOPLE = "people"
    const val PERSON_DETAIL = "person_detail/{id}"
    const val FILMS = "films"
    const val FILM_DETAIL = "film_detail/{id}"
    const val PLANETS = "planets"

    fun personDetail(id: Int) = "person_detail/$id"
    fun filmDetail(id: Int) = "film_detail/$id"
}

@Composable
fun NavGraph(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.HOME, modifier = modifier) {
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToPeople = { navController.navigate(Routes.PEOPLE) },
                onNavigateToFilms = { navController.navigate(Routes.FILMS) },
                onNavigateToPlanets = { navController.navigate(Routes.PLANETS) }
            )
        }
        composable(Routes.PEOPLE) {
            PeopleListScreen(onPersonClick = { id -> navController.navigate(Routes.personDetail(id)) })
        }
        composable(Routes.PERSON_DETAIL) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: return@composable
            PersonDetailScreen(personId = id)
        }
        composable(Routes.FILMS) {
            FilmsListScreen(onFilmClick = { id -> navController.navigate(Routes.filmDetail(id)) })
        }
        composable(Routes.FILM_DETAIL) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: return@composable
            FilmDetailScreen(filmId = id)
        }
        composable(Routes.PLANETS) {
            PlanetsListScreen()
        }
    }
}
