package com.example.calculadorapersonal.data

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.calculadorapersonal.logic.Transaccion
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import java.util.Date


class MainViewModel(private val transaccionDao: TransaccionDao) : ViewModel() {

    // Obtener todas las transacciones como un Flow
    val transacciones: Flow<List<Transaccion>> = transaccionDao.obtenerTodasLasTransacciones()

    // Obtener los totales de ingresos y gastos
    val totalIngresos: Flow<Double?> = transaccionDao.obtenerTotalIngresos()
    val totalGastos: Flow<Double?> = transaccionDao.obtenerTotalGastos()

    // Calcular el saldo disponible combinando los Flujos
    val saldoDisponible: Flow<Double> = combine(totalIngresos, totalGastos) { ingresos, gastos ->
        (ingresos ?: 0.0) - (gastos ?: 0.0)
    }

    // Función para insertar una nueva transacción
    fun insertarTransaccion(monto: Double, descripcion: String, tipo: TipoTransaccion) {
        viewModelScope.launch {
            val nuevaTransaccion = Transaccion(
                fecha = Date(),
                monto = monto,
                descripcion = descripcion,
                tipo = tipo
            )
            transaccionDao.insertarTransaccion(nuevaTransaccion)
        }
    }

    // Función para limpiar todo el historial
    fun limpiarHistorial() {
        viewModelScope.launch {
            transaccionDao.limpiarHistorial()
        }
    }
}