package com.example.appapi

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import coil.compose.rememberAsyncImagePainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import coil.compose.AsyncImage
import coil.compose.rememberImagePainter
import coil.request.ImageRequest


class CocktailsViewModel : ViewModel() {
    // les données reçues de l'API
    private val _cocktails = mutableStateOf(Cocktails(listOf()))
    private val _random_cocktails= mutableStateOf(Cocktails(listOf()))

    // les données exposées à l'IHM
    val cocktails: State<Cocktails> = _cocktails
    val _random: State<Cocktails> = _random_cocktails

    // message d'erreur éventuel
    var errorMessage: String by mutableStateOf("")

    // pour savoir si on doit afficher une attente ou non
    val isLoading: MutableState<Boolean> = mutableStateOf(false)

    // au lancement on récupère les données de l'API
    init {
        Log.d("JB", "oui")
        //generiquefunction("margarita", "getCocktailsbyName")
        generiquefunction("rien","randomCocktail")
        //generiquefunction("A","getCocktailsbyFirstLetter")
        //generiquefunction("123","searchIngredientByName")
        //generiquefunction("456","fullCocktailById")
    }

    @Composable
    fun CocktailItem(cocktail: String?,screenWidth: Dp) {
        val imageUrl = "$cocktail/preview" ?: ""
        Log.d("CocktailItem", "Image URL: $imageUrl")
        AsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                .data(imageUrl)
                .crossfade(true)
                .build(),
            placeholder = painterResource(R.drawable.search),
            contentDescription = stringResource(R.string.app_name),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .border(
                    BorderStroke(1.dp, Color(231, 231, 231)),
                    shape = RoundedCornerShape(18.dp)
                )
                .fillMaxWidth(1f)
                .height(screenWidth)
                .shadow(5.dp, RoundedCornerShape(18.dp))
                .background(Color.White, RoundedCornerShape(18.dp)),
        )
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
            }
            finally {
                isLoading.value = false
            }
        }
    }
}