package com.example.calculadorapersonal.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calculadorapersonal.logic.Item
import com.example.calculadorapersonal.data.MainViewModel

@Composable
fun HistorialScreen(
    mainViewModel: MainViewModel,
    onNavigateBack: () -> Unit
) {
    // Observa el Flow de transacciones que viene del ViewModel
    val transacciones by mainViewModel.transacciones.collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (transacciones.isEmpty()) {
            Text(
                text = "No hay transacciones registradas.",
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(transacciones) { transaccion ->
                    // Usa el Composable 'Item' para mostrar cada transacción de la base de datos
                    Item(transaccion)
                }
            }
        }

        // Botón para regresar
        Button(
            onClick = onNavigateBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Regresar")
        }

        // Botón para limpiar el historial (opcional, podrías tenerlo solo en la calculadora)
        Button(
            onClick = { mainViewModel.limpiarHistorial() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text("Limpiar Historial")
        }
    }
}