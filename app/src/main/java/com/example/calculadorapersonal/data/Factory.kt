package com.example.calculadorapersonal.data

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.calculadorapersonal.data.AppDatabase

class MainViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
            val database = AppDatabase.getDatabase(context)
            @Suppress("UNCHECKED_CAST")
            return MainViewModel(database.transaccionDao()) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}