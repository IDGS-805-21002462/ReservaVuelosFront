package com.diegop.reservavuelosapp.Vista

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.diegop.reservavuelosapp.ViewModel.VuelosViewModel

@Composable
fun AppNavigation(viewModel: VuelosViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "lista") {
        composable("lista") { PantallaPrincipal(viewModel, navController) }
        composable("agregar") { PantallaAgregar(viewModel, navController) }
        composable("editar/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull()
            PantallaEditar(viewModel, navController, id)
        }
    }
}