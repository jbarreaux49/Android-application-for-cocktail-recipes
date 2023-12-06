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
        //generiquefunction("margarita", "getCocktailsbyName")
        //generiquefunction("A","getCocktailsbyFirstLetter")
        //generiquefunction("123","searchIngredientByName")
        //generiquefunction("456","fullCocktailById")
    }


    private fun generiquefunction(name: String,fonctionName : String) {
        isLoading.value = true // Définissez isLoading sur true pour afficher l'indicateur de chargement
        viewModelScope.launch {
            val apiService = APIService.retrofitCocktailsService
            try {
                when(fonctionName){
                    "getCocktailsbyName" ->  _cocktails.value=apiService.getCocktailsbyName(name)
                    "getCocktailsbyFirstLetter" -> _cocktails.value=apiService.getCocktailsbyFirstLetter(name)
                    "searchIngredientByName" -> _cocktails.value=apiService.searchIngredientByName(name)
                    "fullCocktailById" -> _cocktails.value=apiService.fullCocktailById(name)
                    "ingredientById" -> _cocktails.value=apiService.ingredientById(name)
                    "randomCocktail" -> _cocktails.value=apiService.randomCocktail()
                    "searchByIngredient" -> _cocktails.value=apiService.searchByIngredient(name)
                    "filterByalcoholic" -> _cocktails.value=apiService.filterByalcoholic(name)
                    "filterByCategory" -> _cocktails.value=apiService.filterByCategory(name)
                    "filterByGlass" -> _cocktails.value=apiService.filterByGlass(name)
                    "categorie1" -> _cocktails.value=apiService.categorie1()
                    "categorie2" -> _cocktails.value=apiService.categorie2()
                    "categorie3" -> _cocktails.value=apiService.categorie3()
                    "categorie4" -> _cocktails.value=apiService.categorie4()
                    else -> throw IllegalArgumentException("Paramètre faux: $fonctionName")
                }
                Log.d("TAC","size:"+_cocktails.value.drinks.size);
            } catch (e: Exception) {
                errorMessage = e.message.toString()
                Log.d("IMG", "erreur : $errorMessage")
            }
            finally {
                isLoading.value = false
            }
        }
    }
}