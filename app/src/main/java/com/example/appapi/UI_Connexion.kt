package com.example.appapi

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appapi.data.model.Fav
import com.example.appapi.data.model.Identifiant
import kotlinx.coroutines.launch

//ShowRegisterScreen(rvm = bddViewModel)

/* LaunchedEffect(key1 = "toto") {
     lifecycleScope.launch {
         var fav1 = Fav(id = 1, cokctail = "ALCOOOOOOL")
         var fav2 = Fav(id = 1, cokctail = "Julestest")
         var fav3 = Fav(id = 1, cokctail = "ahahah")
         bddViewModel.addFav(fav1)
         bddViewModel.addFav(fav2)
         bddViewModel.addFav(fav3)
         bddViewModel.getFavwithID(1)
         for (fav in bddViewModel.ListeFav) {
             Log.d("JB", "Fav ID: ${fav.id}")
         }
     }
 }*/

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ShowRegisterScreen(rvm: BddViewModel) {

    val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current

    Card(
        modifier = Modifier
            .verticalScroll(state = rememberScrollState(), enabled = true)
            .fillMaxWidth()
            .fillMaxHeight()
            .shadow(8.dp)
            .padding(5.dp),
        shape = RoundedCornerShape(8.dp)
    ) {

        val keyboardController = LocalSoftwareKeyboardController.current

        Column(
            modifier = Modifier.fillMaxWidth(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Connexion/Inscription",
                fontSize = 20.sp,
                modifier = Modifier.padding(10.dp)
            )

            ShowUserName(rvm)
            ShowPassword(rvm)

            ShowButton(rvm, context)
            ShowButton2(rvm,context)
            ShowButton3(rvm, context)
            ShowButton4(rvm, context)
            ShowPlanText(rvm)
        }
    }
}

@Composable
fun ShowPlanText(rvm: BddViewModel) {
    Text(
        text = "name: ${rvm.identifiant.value}",
        fontSize = 20.sp,
        modifier = Modifier.padding(top = 20.dp, bottom = 10.dp)
    )
    Text(
        text = "password: ${rvm.password.value}",
        fontSize = 20.sp,
        modifier = Modifier.padding(10.dp)
    )
}

@Composable
private fun ShowButton(
    rvm: BddViewModel,
    context: Context,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(onClick = {
        coroutineScope.launch {
            if(rvm.verificationIdentifiant(rvm.identifiant.value)) {
                rvm.register()
                var id = Identifiant(identifiant = rvm.identifiant.value, mdp = rvm.password.value)
                rvm.addIdentifiant(id)
            }
        }
    }, enabled = rvm.isEnabledRegisterButton.value) {
        Text("Créer un profil")
    }
}

@Composable
private fun ShowButton2(
    rvm: BddViewModel,
    context: Context,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(
        onClick = {
            coroutineScope.launch {
                if (rvm.verificationUser(rvm.identifiant.value, rvm.password.value)) {
                    Log.d("JB", "Fav ID: ${rvm.idUser}")
                }
            }
        },
        enabled = true, // Co0ndition pour activer ou désactiver le bouton
    ) {
        Text("Connexion")
    }
}

@Composable
private fun ShowButton3(
    rvm: BddViewModel,
    context: Context,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(
        onClick = {
            if (rvm.allowaddfav()) {
                coroutineScope.launch {
                    val randomSuffix = (0..9999).random()
                    val cocktail = "ALCOOOOOOL$randomSuffix"

                    var fav = Fav(id = rvm.idUser, cokctail = cocktail)
                    rvm.addFav(fav)
                }
            }
        },
        enabled = true, // Condition pour activer ou désactiver le bouton
    ) {
        Text("Insertion d'un cocktail avec id de user")
    }
}


@Composable
private fun ShowButton4(
    rvm: BddViewModel,
    context: Context,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(
        onClick = {
            rvm.deconnecter()
        },
        enabled = true, // Co0ndition pour activer ou désactiver le bouton
    ) {
        Text("Deconnexion")
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShowUserName(rvm: BddViewModel) {
    Column(modifier = Modifier.padding(5.dp)) {
        TextField(
            value = rvm.identifiant.value,
            onValueChange = {
                rvm.identifiant.value = it
                rvm.validateUserName()
            },
            isError = rvm.isidentifiantValid.value,
            maxLines = 1,
            modifier = Modifier
                .fillMaxWidth(1f)
                .padding(5.dp),
            label = { Text("User Name") },
            singleLine = true
        )
        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = rvm.identifiantErrMsg.value,
            fontSize = 14.sp,
            color = Color.Red
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ShowPassword(rvm: BddViewModel) {
    Column(modifier = Modifier.padding(5.dp)) {
        TextField(
            value = rvm.password.value,
            onValueChange = {
                rvm.password.value = it
                rvm.validatePassword()

            },
            isError = rvm.isPasswordValid.value,
            maxLines = 1,
            modifier = Modifier
                .fillMaxWidth(1f)
                .padding(5.dp),
            label = { Text("Password") },
            singleLine = true
        )

        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = rvm.passwordErrMsg.value,
            fontSize = 14.sp,
            color = Color.Red
        )
    }
}


