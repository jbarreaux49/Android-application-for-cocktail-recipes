package com.example.appapi

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appapi.ui.components.prefixAlcoholic
import com.example.appapi.ui.components.prefixCategory
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class CocktailsViewModel : ViewModel() {
    // les données reçues de l'API
    var _cocktails = mutableStateOf(Cocktails(listOf()))
    var _random_cocktails= mutableStateOf(Cocktails(listOf()))
    var _selectedCocktail = mutableStateOf(Cocktails(listOf()))

    // les données exposées à l'IHM
    /**
     * Represent the data get from a request of API
     */
    var cocktails: State<Cocktails> = _cocktails
    val random: State<Cocktails> = _random_cocktails
    var selectedCocktail : Cocktail? = null

    // message d'erreur éventuel
    var errorMessage: String by mutableStateOf("")

    // pour savoir si on doit afficher une attente ou non
    val isLoading: MutableState<Boolean> = mutableStateOf(false)

    /**
     * This list represent cocktails with all data
     * Seem to be similar to cocktails but due to API limitation (Not returning all info when filter) we have to compute all infos of cocktails
     */
    private var _stateFlowCocktails = MutableStateFlow(Cocktails(emptyList()))
    val stateFlowCocktails: StateFlow<Cocktails> get() = _stateFlowCocktails

    /**
     * Progression of the loading bar
     */
    private val _progressLoading = MutableStateFlow(0f)
    val progressLoading: StateFlow<Float> = _progressLoading

    var isSearchActive by mutableStateOf(false)

    var searchBarInput: MutableState<String> = mutableStateOf("")

    /**
     * Represent a filter type for the search bar. Example category -> prefixCategory or alcoholic -> prefixAlcoholic
     * If != "" (mean search have a filter) then feed will use cocktailsComputed data otherwise feed will use cocktails data
     */
    var searchBarFilterType: String = ""

    var previousDestination by mutableStateOf<String?>(null)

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

    var selectedNavItem by mutableStateOf(-1)

    var verifconnexion by mutableStateOf(false)

    private var job: Job? = null // Job pour suivre l'exécution en cours

    init {
        Log.d("JB", "oui")
        //generiquefunction("margarita", "getCocktailsbyName")
        genericfunction("rien","randomCocktail")
        //val test  = _random_cocktails.value.drinks.firstOrNull()
        //Log.d("SAM", "Valeur : ${_random_cocktails.value.drinks.firstOrNull()}")
        genericfunction("A","getCocktailsbyFirstLetter")
        //generiquefunction("123","searchIngredientByName")
        //generiquefunction("M","getCocktailsbyFirstLetter")
    }

    fun updateProgressLoading(progression: Int){
        if (progression == 100){
            _progressLoading.value = 0f
        }
        else{
            _progressLoading.value = progression.toFloat() / 100
        }
    }

    fun updateSelectedCocktailById(id: String) {
        isLoading.value = true // Définissez isLoading sur true pour afficher l'indicateur de chargement
        viewModelScope.launch {
            val apiService = APIService.retrofitCocktailsService
            _selectedCocktail.value=apiService.fullCocktailById(id)
            selectedCocktail = _selectedCocktail.value.drinks.firstOrNull()
        }
        isLoading.value = false
    }

    /**
     * @return List of cocktails with all information using a filter
     * (Due to API Limitation : When filter, get a list with missing elements then we need to ask for each element)
     * @param prefixFilter The prefix of the filter (for devs) ex : prefixCategory
     */
    fun updateCocktailsUsingCategory(input: String, prefixFilter: String) {
        Log.d("SAM", "updateCocktailsUsingCategory: input : $input")
        searchBarFilterType = prefixFilter

        // Annuler le job précédent s'il y en a un
        job?.cancel()

        // Reset la list
        _stateFlowCocktails.value = Cocktails(emptyList())

        job = viewModelScope.launch {
            var cocktailsOrigin: Cocktails // Cocktail obtained with category call but éléments missings into it

            // Get cocktail's ids of a filter
            if (prefixFilter == prefixCategory) {
                cocktailsOrigin = try {
                    val apiService = APIService.retrofitCocktailsService
                    apiService.filterByCategory(input)
                } catch (e: Exception) {
                    errorMessage = e.message.toString()
                    Log.d("IMG", "updateCocktailsUsingCategory : $errorMessage")
                    Cocktails(emptyList())
                }
            } else if (prefixFilter == prefixAlcoholic) {
                cocktailsOrigin = try {
                    val apiService = APIService.retrofitCocktailsService
                    apiService.filterByalcoholic(input)
                } catch (e: Exception) {
                    errorMessage = e.message.toString()
                    Log.d("IMG", "updateCocktailsUsingCategory : $errorMessage")
                    Cocktails(emptyList())
                }
            } else {
                throw Exception("updateCocktailsUsingCategory: prefixFilter incorrect")
            }

            // Call all elements of a cocktail
            try {
                cocktailsOrigin.drinks.forEachIndexed { index, cocktail ->
                    // LoadingIndicator
                    val progress = ((index + 1) * 100) / cocktailsOrigin.drinks.size
                    updateProgressLoading(progress)

                    val idDrink = cocktail.idDrink
                    val apiService = APIService.retrofitCocktailsService

                    try {
                        val updatedCocktails =
                            Cocktails(_stateFlowCocktails.value.drinks + apiService.fullCocktailById(idDrink).drinks)
                        _stateFlowCocktails.emit(updatedCocktails)
                        Log.d("SAM", "updateCocktailsUsingCategory: est ${_stateFlowCocktails.value.drinks.firstOrNull()?.idDrink}")
                    } catch (e: Exception) {
                        errorMessage = e.message.toString()
                        Log.d("IMG", "updateCocktailsUsingCategory : Error : $errorMessage, id : $idDrink")
                        _stateFlowCocktails.value = Cocktails(emptyList())
                    }
                    delay(500)
                }
            } finally {
                job = null // Réinitialiser le job lorsque tout est terminé
            }
        }
    }


    fun genericfunction(name: String, fonctionName : String) {
        searchBarFilterType = ""

        Log.d("SAM", "genericfunction: ${name}")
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