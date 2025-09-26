package com.example.calculadorapersonal.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadorapersonal.data.MainViewModel
import com.example.calculadorapersonal.data.TipoTransaccion
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun Calculadora(
    mainViewModel: MainViewModel,
    onNavigateToHistorial: () -> Unit
) {
    // Variables de estado para los campos del formulario
    var montoInput by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var tipoTransaccion by remember { mutableStateOf(TipoTransaccion.INGRESO) }

    // Variables de estado para los totales, obtenidos del ViewModel
    val saldo by mainViewModel.saldoDisponible.collectAsState(initial = 0.0)
    val ingresos by mainViewModel.totalIngresos.collectAsState(initial = 0.0)
    val gastos by mainViewModel.totalGastos.collectAsState(initial = 0.0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Muestra los totales en tiempo real
        Text(text = "Saldo: $${String.format("%.2f", saldo)}", fontSize = 24.sp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text(text = "Ingresos: $${String.format("%.2f", ingresos)}", color = Color.Green)
            Text(text = "Gastos: $${String.format("%.2f", gastos)}", color = Color.Red)
        }

        // Campo para el monto
        OutlinedTextField(
            value = montoInput,
            onValueChange = { montoInput = it },
            label = { Text("Monto") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // Campo para la descripción
        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        // Selector para el tipo de transacción
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { tipoTransaccion = TipoTransaccion.INGRESO },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (tipoTransaccion == TipoTransaccion.INGRESO)
                        MaterialTheme.colorScheme.primary else Color.Gray
                ),
                modifier = Modifier.weight(1f)
            ) {
                Text("Ingreso")
            }
            Button(
                onClick = { tipoTransaccion = TipoTransaccion.GASTO },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (tipoTransaccion == TipoTransaccion.GASTO)
                        MaterialTheme.colorScheme.primary else Color.Gray
                ),
                modifier = Modifier.weight(1f)
            ) {
                Text("Gasto")
            }
        }

        // Botón para guardar la transacción
        Button(
            onClick = {
                val monto = montoInput.toDoubleOrNull()
                if (monto != null && descripcion.isNotBlank()) {
                    mainViewModel.insertarTransaccion(
                        monto = monto,
                        descripcion = descripcion,
                        tipo = tipoTransaccion
                    )
                    montoInput = ""
                    descripcion = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar Transacción")
        }

        // Botón para ir al historial
        Button(
            onClick = onNavigateToHistorial,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver Historial")
        }
    }
}