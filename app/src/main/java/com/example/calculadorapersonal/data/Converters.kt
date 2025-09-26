package com.example.calculadorapersonal.data

import androidx.room.TypeConverter
import java.util.Date

class Converters {
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    @TypeConverter
    fun fromTipoTransaccion(value: String): TipoTransaccion {
        return enumValueOf(value)
    }

    @TypeConverter
    fun tipoTransaccionToString(tipo: TipoTransaccion): String {
        return tipo.name
    }
}