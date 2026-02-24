package com.atom.appnavnombres.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.atom.appnavnombres.Views.PantallaA
import com.atom.appnavnombres.Views.PantallaB
import com.atom.appnavnombres.Views.PantallaC

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "pantallaA"
    ) {
        composable(route = "pantallaA") {
            PantallaA(navController)
        }

        composable(route = "pantallaB/{nombre}") { backStackEntry ->
            val nombreRecibido = backStackEntry.arguments?.getString("nombre")
            PantallaB(navController = navController, nombre = nombreRecibido)
        }

        composable(route = "pantallaC") {
            PantallaC(navController)
        }
    }
}