package com.example.appapi

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class CocktailsViewModel : ViewModel() {
    // les données reçues de l'API
    private val _cocktails = mutableStateOf(Cocktails(listOf()))


    // les données exposées à l'IHM
    val cocktails: State<Cocktails> = _cocktails

    // message d'erreur éventuel
    var errorMessage: String by mutableStateOf("")

    // pour savoir si on doit afficher une attente ou non
    val isLoading: MutableState<Boolean> = mutableStateOf(false)

    // au lancement on récupère les données de l'API
    init {
        getCocktails()
    }

    // on tente de récupée les données de l'API. Tout est interruptible (suspend function) ==> launch
    private fun getCocktails() {
        isLoading.value = true // Définissez isLoading sur true pour afficher l'indicateur de chargement
        viewModelScope.launch {
            val apiService = APIService.retrofitPhotosService
            try {
                _cocktails.value = apiService.getCocktails()
                Log.d("TAC","size:"+_cocktails.value.drinks.size);
            } catch (e: Exception) {
                errorMessage = e.message.toString()
                Log.d("IMG", "erreur : $errorMessage")
            }
            finally {
                isLoading.value = false // Réinitialisez isLoading à false après la réponse ou en cas d'erreur
            }
        }
    }

}