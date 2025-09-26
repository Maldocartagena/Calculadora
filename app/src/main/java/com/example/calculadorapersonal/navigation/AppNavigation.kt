package com.example.calculadorapersonal.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.calculadorapersonal.ui.Calculadora
import com.example.calculadorapersonal.ui.HistorialScreen
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import com.example.calculadorapersonal.data.MainViewModel
import com.example.calculadorapersonal.data.MainViewModelFactory

// Composable maneja la navegacion entre pantallas

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    // Crea una ÚNICA instancia del ViewModel aquí
    val mainViewModel: MainViewModel = viewModel(
        factory = MainViewModelFactory(LocalContext.current)
    )

    NavHost(
        navController = navController,
        startDestination = "calculadora"
    ) {
        // Pantalla de calculadora (interfaz inicial)
        composable("calculadora") {
            Calculadora(
                // Pasa el ViewModel como parametro
                mainViewModel = mainViewModel,
                onNavigateToHistorial = {
                    navController.navigate("historial")
                }
            )
        }
        // Pantalla de historial
        composable("historial") {
            HistorialScreen(
                // Pasa el ViewModel como parametro
                mainViewModel = mainViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}