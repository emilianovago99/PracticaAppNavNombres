package com.atom.appnavnombres.Views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun PantallaC(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Pantalla C - Confirmación")
        Text("¡Proceso finalizado con éxito!")

        Button(onClick = {
            navController.navigate("pantallaA") {
                popUpTo("pantallaA") { inclusive = true }
            }
        }) {
            Text("Regresar al inicio")
        }
    }
}