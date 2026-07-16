package com.diegop.reservavuelosapp.Vista

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.diegop.reservavuelosapp.Modelo.Vuelo
import com.diegop.reservavuelosapp.ViewModel.VuelosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAgregar(viewModel: VuelosViewModel, navController: NavController) {
    var origen by remember { mutableStateOf("") }
    var destino by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var aerolinea by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    var errorValidacion by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar Vuelo") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            if (errorValidacion) {
                Text(
                    text = "Todos los campos son obligatorios y el precio debe ser numérico.",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }

            OutlinedTextField(
                value = origen,
                onValueChange = { origen = it },
                label = { Text("Origen") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = destino,
                onValueChange = { destino = it },
                label = { Text("Destino") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = fecha,
                onValueChange = { fecha = it },
                label = { Text("Fecha (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = aerolinea,
                onValueChange = { aerolinea = it },
                label = { Text("Aerolínea") },
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
            )
            OutlinedTextField(
                value = precio,
                onValueChange = { precio = it },
                label = { Text("Precio") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            )

            Button(
                onClick = {
                    val precioDouble = precio.toDoubleOrNull()
                    // Validación de datos antes de enviar al servidor[cite: 2]
                    if (origen.isNotBlank() && destino.isNotBlank() && fecha.isNotBlank() && aerolinea.isNotBlank() && precioDouble != null) {
                        errorValidacion = false
                        val nuevoVuelo = Vuelo(
                            origen = origen,
                            destino = destino,
                            fecha = fecha,
                            aerolinea = aerolinea,
                            precio = precioDouble
                        )
                        viewModel.agregarVuelo(nuevoVuelo) {
                            navController.popBackStack() // Regresa a la lista al terminar
                        }
                    } else {
                        errorValidacion = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Vuelo")
            }
        }
    }
}