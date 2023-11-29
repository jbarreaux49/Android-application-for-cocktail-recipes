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
                // on pourrait avoir une variable dans Compose qui écoute errorMessage (qui serait
                // un MutableStateOf<String>), et le passage à "non vide" afficherait une boite
                // d'alerte contenant le message d'erreur.
                // On peut tester la gestion d'erreur déjà ici en mettant le téléphone en mode avion,
                // ou en appelant un mauvais endpoint (photo au lieu de photos par exemple --> 404)
                Log.d("IMG", "erreur : $errorMessage")
            }
            finally {
                isLoading.value = false // Réinitialisez isLoading à false après la réponse ou en cas d'erreur
            }
        }
    }

}