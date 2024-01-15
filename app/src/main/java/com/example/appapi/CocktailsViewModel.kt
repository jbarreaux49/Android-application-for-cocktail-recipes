package com.example.appapi

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import kotlinx.coroutines.delay



class CocktailsViewModel : ViewModel() {
    // les données reçues de l'API
    var _cocktails = mutableStateOf(Cocktails(listOf()))
    private val _random_cocktails= mutableStateOf(Cocktails(listOf()))

    // les données exposées à l'IHM
    var cocktails: State<Cocktails> = _cocktails
    val random: State<Cocktails> = _random_cocktails




    // message d'erreur éventuel
    var errorMessage: String by mutableStateOf("")

    // pour savoir si on doit afficher une attente ou non
    val isLoading: MutableState<Boolean> = mutableStateOf(false)

    var isSearchActive by mutableStateOf(false)


    var text: MutableState<String> = mutableStateOf("")



    /**
     * Representation of cards in search and favorites screens
     */
    var isGrid: MutableState<Boolean> = mutableStateOf(true)

    /**
     * Represent the selected cocktail for the recipe screen (detailed view of a recipe). Null by default
     */
    val _selectedCocktailsearch= mutableStateOf(Cocktails(listOf()))
    var selectedCocktailsearch: State<Cocktails> = _selectedCocktailsearch

    val _selectedCocktailfav= mutableStateOf(Cocktails(listOf()))
    var selectedCocktailfav: State<Cocktails> = _selectedCocktailfav

    val _selectedCocktailhome= mutableStateOf(Cocktails(listOf()))
    var selectedCocktailhome: State<Cocktails> = _selectedCocktailhome

    var screen_infosearch by mutableStateOf(false)
    var screen_infohome by mutableStateOf(false)
    var screen_infofav by mutableStateOf(false)


    var verifconnexion by mutableStateOf(false)

    init {
        Log.d("JB", "oui")
        //generiquefunction("margarita", "getCocktailsbyName")
        generiquefunction("rien","randomCocktail")
        //val test  = _random_cocktails.value.drinks.firstOrNull()
        //Log.d("SAM", "Valeur : ${_random_cocktails.value.drinks.firstOrNull()}")
        generiquefunction("A","getCocktailsbyFirstLetter")
        //generiquefunction("123","searchIngredientByName")
        //generiquefunction("M","getCocktailsbyFirstLetter")
    }

    fun splitStringByColon(input: String) {
        if(input=="Filter:Alcoholic") {
            generiquefunction("Alcoholic","filterByalcoholic")
        }
        else if (input=="Filter:Ordinary_Drink") {
            generiquefunction("Ordinary_Drink","filterByCategory")
        }
        else if (input=="Filter:Soft") {
            generiquefunction("Non_Alcoholic","filterByalcoholic")
        }
        else if(input=="Filter:Cocktail") {
            generiquefunction("Cocktail","filterByCategory")
        }
        else {
            generiquefunction(input,"getCocktailsbyName")
        }
    }

    fun getByID(name: String) {
        isLoading.value = true // Définissez isLoading sur true pour afficher l'indicateur de chargement
        viewModelScope.launch {
            val apiService = APIService.retrofitCocktailsService
            if(screen_infohome)
                _selectedCocktailhome.value=apiService.fullCocktailById(name)
            else if(screen_infofav) {
                _selectedCocktailfav.value=apiService.fullCocktailById(name)
            }
            else if (screen_infosearch) {
                _selectedCocktailsearch.value=apiService.fullCocktailById(name)
            }
        }
    }


    fun generiquefunction(name: String,fonctionName : String) {
        isLoading.value = true // Définissez isLoading sur true pour afficher l'indicateur de chargement
        viewModelScope.launch {
            val apiService = APIService.retrofitCocktailsService
            try {
                when(fonctionName){
                    "getCocktailsbyName" ->  _cocktails.value=apiService.getCocktailsbyName(name)
                    "getCocktailsbyFirstLetter" -> _cocktails.value=apiService.getCocktailsbyFirstLetter(name)
                    "searchIngredientByName" -> _cocktails.value=apiService.searchIngredientByName(name)
                    "ingredientById" -> _cocktails.value=apiService.ingredientById(name)
                    "randomCocktail" -> _random_cocktails.value=apiService.randomCocktail()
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
                _cocktails.value= Cocktails(emptyList())
            }
            finally {
                isLoading.value = false
            }
        }
    }
}