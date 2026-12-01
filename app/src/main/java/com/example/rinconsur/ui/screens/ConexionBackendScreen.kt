
package com.example.rinconsur.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.rinconsur.data.remote.MovimientoDto
import com.example.rinconsur.viewmodel.MovimientoViewModel

@Composable
fun ConexionBackendScreen(
    movimientoViewModel: MovimientoViewModel = viewModel()
) {
    val movimientos = movimientoViewModel.movimientosServidor
    val mensaje = movimientoViewModel.mensajeServidor

    var accesoEntrada by remember { mutableStateOf("1") }
    var accesoSalida by remember { mutableStateOf("2") }
    var sexo by remember { mutableStateOf("Femenino") }
    var rangoEdad by remember { mutableStateOf("18-30") }
    var tipoFlujo by remember { mutableStateOf("Entrada") }
    var acompanantes by remember { mutableStateOf("1") }

    LaunchedEffect(Unit) {
        movimientoViewModel.obtenerMovimientosServidor()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            "Conexión con Rincón Sur",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Registrar movimiento", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = accesoEntrada,
            onValueChange = { accesoEntrada = it },
            label = { Text("Acceso de entrada") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = accesoSalida,
            onValueChange = { accesoSalida = it },
            label = { Text("Acceso de salida") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = sexo,
            onValueChange = { sexo = it },
            label = { Text("Sexo") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = rangoEdad,
            onValueChange = { rangoEdad = it },
            label = { Text("Rango de edad") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tipoFlujo,
            onValueChange = { tipoFlujo = it },
            label = { Text("Tipo de flujo") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = acompanantes,
            onValueChange = { acompanantes = it },
            label = { Text("Acompañantes") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val entrada = accesoEntrada.toIntOrNull()
                val salida = accesoSalida.toIntOrNull()
                val cantidad = acompanantes.toIntOrNull()

                if (
                    entrada != null &&
                    salida != null &&
                    cantidad != null &&
                    sexo.isNotBlank() &&
                    rangoEdad.isNotBlank() &&
                    tipoFlujo.isNotBlank()
                ) {
                    movimientoViewModel.guardarMovimientoServidor(
                        MovimientoDto(
                            accesoEntrada = entrada,
                            accesoSalida = salida,
                            sexo = sexo,
                            rangoEdad = rangoEdad,
                            tipoFlujo = tipoFlujo,
                            acompanantes = cantidad,
                            fechaHora = System.currentTimeMillis()
                        )
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar en MySQL")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(mensaje)

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                movimientoViewModel.obtenerMovimientosServidor()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Consultar movimientos")
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

        Text("Movimientos registrados", style = MaterialTheme.typography.titleMedium)

        LazyColumn {
            items(movimientos) { movimiento ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("ID: ${movimiento.id}")
                        Text("Sexo: ${movimiento.sexo}")
                        Text("Edad: ${movimiento.rangoEdad}")
                        Text("Flujo: ${movimiento.tipoFlujo}")
                        Text("Acompañantes: ${movimiento.acompanantes}")
                    }
                }
            }
        }
    }
}
