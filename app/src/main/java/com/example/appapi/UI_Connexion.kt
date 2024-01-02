package com.example.appapi

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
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

    //val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current

    val keyboardController = LocalSoftwareKeyboardController.current
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(0.95f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "sipology",
                style = TextStyle(
                    color=accentColor,
                    fontFamily = FontFamily(Font(R.font.sfpro)),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 25.sp
                ),
                modifier = Modifier.align(Alignment.Start)
            )
            Text(
                text = "Connexion",
                fontSize = 20.sp,
                modifier = Modifier.padding(10.dp)
            )
            ShowUserName(rvm)
            ShowPassword(rvm)
            Row {
                ShowButton(rvm, context)
                ShowButton2(rvm, context)
            }
            if(rvm.errormessageconnexion) {
                Text(
                    text = "Mauvais login ou mot de passe",
                    fontSize = 15.sp,
                    modifier = Modifier.padding(10.dp),
                    color = Color.Red
                )
            }
            //ShowButton3(rvm, context)
            //ShowButton4(rvm, context)
            //ShowPlanText(rvm)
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
fun ShowButton(
    rvm: BddViewModel,
    context: Context,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(onClick = {
        coroutineScope.launch {
            rvm.screenconnexion=false
            rvm.screenfavoris=false
            rvm.screencree_profil=true
            rvm.identifiant.value=""
            rvm.password.value=""
            rvm.confirmer_password.value=""
            rvm.confirmpasswordErrMsg.value=""
            rvm.identifiantErrMsg.value=""
            rvm.passwordErrMsg.value=""
            rvm.errormessageconnexion=false
        }
    }, enabled = true,
        modifier = Modifier.padding(10.dp)){
        Text("Créer un profil")
    }
}

@Composable
fun ShowButton2(
    rvm: BddViewModel,
    context: Context,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(
        onClick = {
            coroutineScope.launch {
                if (rvm.verificationUser(rvm.identifiant.value, rvm.password.value)) {
                    Log.d("JB", "Fav ID: ${rvm.idUser}")
                    rvm.register()
                    rvm.screenconnexion=false
                    rvm.screenfavoris=true
                    rvm.screencree_profil=false
                    rvm.errormessageconnexion=false
                }
                else {
                    rvm.identifiant.value=""
                    rvm.password.value=""
                    rvm.errormessageconnexion=true
                }
            }
        },
        enabled = rvm.isEnabledRegisterButtonConnexion.value, modifier = Modifier.padding(10.dp)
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





@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowUserName(rvm: BddViewModel) {
    Column(modifier = Modifier.padding(5.dp)) {
        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = "Identifiant:",
        )
        TextField(
            value = rvm.identifiant.value,
            onValueChange = {
                rvm.identifiant.value = it
                rvm.validateUserName()
            },
            isError = rvm.isidentifiantValid.value,
            maxLines = 1,
            modifier = Modifier
                .fillMaxWidth(0.75f)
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
fun ShowPassword(rvm: BddViewModel) {
    Column(modifier = Modifier.padding(5.dp)) {
        Text(
            modifier = Modifier.padding(start = 8.dp),
            text = "Mot de passe:",
        )
        TextField(
            value = rvm.password.value,
            onValueChange = {
                rvm.password.value = it
                rvm.validatePassword()

            },
            isError = rvm.isPasswordValid.value,
            maxLines = 1,
            modifier = Modifier
                .fillMaxWidth(0.75f)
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




