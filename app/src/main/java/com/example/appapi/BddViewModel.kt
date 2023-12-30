package com.example.appapi

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.appapi.data.model.Identifiant
import com.example.appapi.data.model.Fav
import com.example.appapi.data.repository.TacRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.launch



class BddViewModel(private val repository: TacRepository) : ViewModel() {
    //var identifiants: Flow<List<Identifiant>> = repository.getIdentifiantFromRoom()

    init{
        Log.d("JB","initialisation")
    }

    fun test() {
        Log.d("JB","initialisation")
    }

    suspend fun addIdentifiant(identifiant: Identifiant) {
        repository.addIdentifiantToRoom(identifiant)
    }

    class BddViewModelFactory(private val repository: TacRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            Log.d(
                "JB",
                "testViewModel"
            )
            if (modelClass.isAssignableFrom(BddViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return BddViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
