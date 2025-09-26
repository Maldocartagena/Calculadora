package com.example.calculadorapersonal.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.example.calculadorapersonal.logic.Transaccion
import kotlinx.coroutines.flow.Flow

@Dao
interface TransaccionDao {

    @Insert
    suspend fun insertarTransaccion(transaccion: Transaccion)

    @Query("DELETE FROM transacciones")
    suspend fun limpiarHistorial()

    @Query("SELECT * FROM transacciones ORDER BY fecha DESC")
    fun obtenerTodasLasTransacciones(): Flow<List<Transaccion>>

    @Transaction
    @Query("SELECT SUM(monto) FROM transacciones WHERE tipo = 'INGRESO'")
    fun obtenerTotalIngresos(): Flow<Double?>

    @Transaction
    @Query("SELECT SUM(monto) FROM transacciones WHERE tipo = 'GASTO'")
    fun obtenerTotalGastos(): Flow<Double?>
}