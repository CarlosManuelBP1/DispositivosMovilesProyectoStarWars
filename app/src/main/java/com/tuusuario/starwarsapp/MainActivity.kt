package com.tuusuario.starwarsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.tuusuario.starwarsapp.ui.theme.StarWarsTheme
import com.tuusuario.starwarsapp.navigation.NavGraph

class MainActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StarWarsTheme {
                NavGraph()
            }
        }
    }
}
