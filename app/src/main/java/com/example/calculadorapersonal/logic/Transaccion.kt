package com.example.calculadorapersonal.logic

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.calculadorapersonal.data.TipoTransaccion
import java.util.Date

@Entity(tableName = "transacciones")
data class Transaccion(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val fecha: Date,
    val monto: Double,
    val descripcion: String,
    val tipo: TipoTransaccion
)
