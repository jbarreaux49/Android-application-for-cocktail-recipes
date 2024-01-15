package com.example.appapi.ui.components.screens

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.appapi.BddViewModel
import com.example.appapi.CocktailsViewModel
import com.example.appapi.ui.components.Content
import com.example.appapi.ui.components.accountName
import kotlinx.coroutines.launch

@Composable
fun FavoritesScreen(navController: NavHostController, viewModel: CocktailsViewModel, bddViewModel: BddViewModel){
    val space = 10.dp

    Content(navController = navController, viewModel = viewModel, bddViewModel = bddViewModel) {
        Spacer(modifier = Modifier.size(space))
    }
}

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
            //ShowButton3(rvm = rvm)
            ShowButton4(rvm = rvm)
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
                                        .clickable {
                                            cocktailrvm.screen_infofav=true
                                            cocktailrvm.updateSelectedCocktailById("${rvm.ListeFav[index].id_cocktail}")
                                        }
                                    //.background(Color.Yellow)
                                ) {
                                        smallCard(
                                                imageUrl = rvm.ListeFav[index].adresseimage,
                                                textName = rvm.ListeFav[index].name,
                                                glass = rvm.ListeFav[index].categorie,
                                                difficulty = rvm.ListeFav[index].difficulte,
                                                date = rvm.ListeFav[index].date
                                            )


                                }
                                Spacer(modifier = Modifier.fillMaxSize(0.03f))
                                if (index + 1 < rvm.ListeFav.size) {
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable {
                                                cocktailrvm.screen_infofav=true
                                                cocktailrvm.updateSelectedCocktailById("${rvm.ListeFav[index+1].id_cocktail}")
                                            }
                                    ) {
                                            smallCard(
                                                imageUrl = rvm.ListeFav[index+1].adresseimage,
                                                textName = rvm.ListeFav[index+1].name,
                                                glass = rvm.ListeFav[index+1].categorie,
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
            if (rvm.isConnected()) {
                coroutineScope.launch {
                    Log.d("JB", "Taille de la liste constante avant l'ajout : ${rvm.ListeFav.size}")

                }
            }
        },
        enabled = true, // Condition pour activer ou désactiver le bouton
    ) {
        Text("Bouton de test: Insertion d'un cocktail avec id de user")
    }
}