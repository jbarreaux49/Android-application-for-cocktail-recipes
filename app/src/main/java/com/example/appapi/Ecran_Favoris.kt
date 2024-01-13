package com.example.appapi.ui.components.screens

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appapi.BddViewModel
import com.example.appapi.Cocktail
import com.example.appapi.Cocktails
import com.example.appapi.CocktailsViewModel
import com.example.appapi.R
import com.example.appapi.accentColor
import com.example.appapi.data.model.Fav
import com.example.appapi.ui.components.accountName
import com.example.appapi.ui.components.searchBar
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun ShowEcranFavoris(rvm: BddViewModel,cocktailrvm: CocktailsViewModel) {
    val space = 10.dp
    val bottomBarHeight = 70.dp

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .verticalScroll(rememberScrollState())
        ) {
            if (rvm != null) {
                accountName(rvm)
            }
            Row {
                ShowButton3(rvm = rvm)
                ShowButton4(rvm = rvm)
            }
            Spacer(modifier = Modifier.size(space))
            Spacer(modifier = Modifier.size(space))
            Log.d("JB", "Taille ListeFav ${rvm.ListeFav.size}")
                rvm.ListeFav.forEachIndexed { index, cocktail ->
                    Log.d("JB","index : ${index}")
                    var size = 1f
                    if (index % 2 == 0) {
                        if (index + 1 < rvm.ListeFav.size) {
                            size = 1f
                        } else {
                            size = 0.5f
                        }
                        Column(modifier = Modifier.fillMaxWidth(size)) {
                            Row(horizontalArrangement = Arrangement.SpaceEvenly) {

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                    //.background(Color.Yellow)
                                ) {
                                        smallCard(
                                                imageUrl = rvm.ListeFav[index].adresseimage,
                                                textName = rvm.ListeFav[index].name,
                                                textCategory = rvm.ListeFav[index].categorie,
                                                difficulty = rvm.ListeFav[index].difficulte,
                                                date = rvm.ListeFav[index].date
                                            )


                                }
                                Spacer(modifier = Modifier.fillMaxSize(0.03f))
                                if (index + 1 < rvm.ListeFav.size) {
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                    ) {
                                            smallCard(
                                                imageUrl = rvm.ListeFav[index+1].adresseimage,
                                                textName = rvm.ListeFav[index+1].name,
                                                textCategory = rvm.ListeFav[index+1].categorie,
                                                difficulty = rvm.ListeFav[index+1].difficulte,
                                                date = rvm.ListeFav[index+1].date
                                            )


                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.size(15.dp))
                    }
                }
            Spacer(modifier = Modifier.size(bottomBarHeight))
            }
        }
    }









@Composable
private fun ShowButton4(
    rvm: BddViewModel,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(
        onClick = {
            rvm.deconnecter()
        },
        enabled = true,
    ) {
        Text("Deconnexion")
    }
}


//BOUTON DE TEST !
@Composable
private fun ShowButton3(
    rvm: BddViewModel,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(
        onClick = {
            if (rvm.allowaddfav()) {
                coroutineScope.launch {
                    Log.d("JB", "Taille de la liste constante avant l'ajout : ${rvm.ListeFav.size}")

                    var fav = Fav(id = rvm.idUser, name = "test", id_cocktail =11007, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav2 = Fav(id = rvm.idUser, name = "test", id_cocktail =11008, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav3 = Fav(id = rvm.idUser, name = "test", id_cocktail =11009, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav4 = Fav(id = rvm.idUser, name = "test", id_cocktail =11010, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav5 = Fav(id = rvm.idUser, name = "test", id_cocktail =11011, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav6 = Fav(id = rvm.idUser, name = "test", id_cocktail =11012, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav7 = Fav(id = rvm.idUser, name = "test", id_cocktail =11013, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav8 = Fav(id = rvm.idUser, name = "test", id_cocktail =11014, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav9 = Fav(id = rvm.idUser, name = "test", id_cocktail =11015, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav10 = Fav(id = rvm.idUser, name = "test", id_cocktail =11016, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    var fav11 = Fav(id = rvm.idUser, name = "test", id_cocktail =11017, categorie = "test", adresseimage = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview", date = "oui", difficulte = 0)
                    rvm.addFav(fav)
                    rvm.addFav(fav2)
                    rvm.addFav(fav3)
                    rvm.addFav(fav4)
                    rvm.addFav(fav5)
                    rvm.addFav(fav6)
                    rvm.addFav(fav7)
                    rvm.addFav(fav8)
                    rvm.addFav(fav9)
                    rvm.addFav(fav10)
                    rvm.addFav(fav11)
                }
            }
        },
        enabled = true, // Condition pour activer ou désactiver le bouton
    ) {
        Text("Bouton de test: Insertion d'un cocktail avec id de user")
    }
}