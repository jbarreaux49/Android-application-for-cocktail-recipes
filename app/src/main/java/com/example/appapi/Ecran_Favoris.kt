package com.example.appapi.ui.components.screens

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.appapi.BddViewModel
import com.example.appapi.R
import com.example.appapi.accentColor
import com.example.appapi.data.model.Fav
import kotlinx.coroutines.launch

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun ShowEcranFavoris(rvm: BddViewModel) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(0.95f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = rvm.cocktailUser.name,
                style = TextStyle(
                    color= accentColor,
                    fontFamily = FontFamily(Font(R.font.sfpro)),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 25.sp
                ),
                modifier = Modifier.align(Alignment.Start)
            )
            LazyColumn {
                items(rvm.ListeFav) { cocktail ->
                    Text(text = "id: ${cocktail.id}")
                    Text(text = "cocktail: ${cocktail.id_cocktail}")
                    Log.d("JB", "oui")
                }
                items(rvm.ListeFavMutable) { cocktail ->
                    Text(text = "id: ${cocktail.id}")
                    Text(text = "cocktail: ${cocktail.id_cocktail}")
                    Log.d("JB", "oui")
                }
            }
            Row {
                ShowButton4(rvm = rvm)
                ShowButton3(rvm = rvm)
            }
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

                    var fav = Fav(id = rvm.idUser, id_cocktail =11007)
                    var fav2 = Fav(id = rvm.idUser, id_cocktail =11008)
                    var fav3 = Fav(id = rvm.idUser, id_cocktail =11009)
                    rvm.addFav(fav)
                    rvm.addFav(fav2)
                    rvm.addFav(fav3)
                    //Filtre pas fini car on prend pas en compte les doubles de ListeFAVMutabble !!!
                    rvm.ListeFavMutable= rvm.ListeFavMutable + fav
                    rvm.ListeFavMutable= rvm.ListeFavMutable + fav2
                    rvm.ListeFavMutable= rvm.ListeFavMutable + fav3
                    rvm.filterListeFavMutable()
                    Log.d("JB", "Taille de la liste Mutable : ${rvm.ListeFavMutable.size}")
                }
            }
        },
        enabled = true, // Condition pour activer ou désactiver le bouton
    ) {
        Text("Bouton de test: Insertion d'un cocktail avec id de user")
    }
}