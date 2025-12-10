package com.tuusuario.starwarsapp.ui.screens
import com.tuusuario.starwarsapp.R

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp




@Composable
fun HomeScreen(
    onNavigateToPeople: () -> Unit,
    onNavigateToFilms: () -> Unit,
    onNavigateToPlanets: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {


        Image(
            painter = painterResource(id = R.drawable.star_wars),
            contentDescription = "Fondo de Star Wars",
            modifier = Modifier.size(300.dp)
                               .align(Alignment.TopCenter)
                               .padding(top = 50.dp),
            contentScale = ContentScale.Fit,
            alpha = 0.8f
        )


        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "EXPLORA EL UNIVERSO DE STAR WARS",
                style = MaterialTheme.typography.h6,
                color = Color.Black, // Texto en blanco para que se vea sobre el fondo
                modifier = Modifier.padding(16.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))


            Button(
                onClick = onNavigateToPeople,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text(text = "Personajes")
            }

            Spacer(modifier = Modifier.height(8.dp))


            Button(
                onClick = onNavigateToFilms,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text(text = "Películas")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onNavigateToPlanets,
                colors = ButtonDefaults.buttonColors(
                    backgroundColor = Color.Red,
                    contentColor = Color.White
                )
            ) {
                Text(text = "Planetas")
            }
        }
    }
}