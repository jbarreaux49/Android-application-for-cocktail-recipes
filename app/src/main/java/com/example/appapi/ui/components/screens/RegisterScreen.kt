package com.example.appapi.ui.components.screens

import android.util.Log
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appapi.BddViewModel
import com.example.appapi.R
import com.example.appapi.accentColor
import com.example.appapi.data.model.Identifiant
import kotlinx.coroutines.launch

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun ShowEcranProfil(rvm: BddViewModel) {

    //val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current

    val keyboardController = LocalSoftwareKeyboardController.current
    Box(
        modifier = Modifier.fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    keyboardController?.hide()
                }
            },
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(0.95f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "sipology",
                style = TextStyle(
                    color= accentColor,
                    fontFamily = FontFamily(Font(R.font.sfpro)),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 25.sp
                ),
                modifier = Modifier.align(Alignment.Start)
            )
            Text(
                text = "Créer un profil",
                fontSize = 20.sp,
                modifier = Modifier.padding(10.dp)
            )
            ShowUserName(rvm)
            ShowPassword(rvm)
            ShowConfirmPassword(rvm)
            Row {
                CreerProfil(rvm = rvm)
                RevenirConnexion(rvm = rvm)
            }
            if(rvm.errormessage) {
                Text(
                    text = "Identifiant déjà utilisé",
                    fontSize = 15.sp,
                    modifier = Modifier.padding(10.dp),
                    color = Color.Red
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShowConfirmPassword(rvm: BddViewModel) {
        Column(modifier = Modifier.padding(5.dp)) {
            Text(
                modifier = Modifier.padding(start = 8.dp),
                text = "Confirmation du Mot de passe:",
            )
            TextField(
                value = rvm.confirmer_password.value,
                onValueChange = {
                    rvm.confirmer_password.value = it
                    rvm.validate_confirm_Password()
                },
                isError = rvm.isConfirmPasswordValid.value,
                maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth(0.75f)
                    .padding(5.dp),
                label = { Text("Confirmation du Mot de passe") },
                singleLine = true
            )

            Text(
                modifier = Modifier.padding(start = 8.dp),
                text = rvm.confirmpasswordErrMsg.value,
                fontSize = 14.sp,
                color = Color.Red
            )
        }
}

@Composable
fun CreerProfil(
    rvm: BddViewModel,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(onClick = {
        coroutineScope.launch {
            if(rvm.verificationIdentifiant(rvm.identifiant.value)) {
                rvm.register()
                var id = Identifiant(identifiant = rvm.identifiant.value, mdp = rvm.password.value)
                rvm.addIdentifiant(id)
                if (rvm.verificationUser(rvm.identifiant.value, rvm.password.value)) {
                    rvm.getFavwithID(rvm.idUser)
                    rvm.screenconnexion = false
                    rvm.screenfavoris = true
                    rvm.screencree_profil = false
                    rvm.identifiant.value=""
                    rvm.password.value=""
                    rvm.confirmer_password.value=""

                    rvm.confirmpasswordErrMsg.value=""
                    rvm.identifiantErrMsg.value=""
                    rvm.passwordErrMsg.value=""
                    rvm.errormessage=false
                    Log.d("JB", "User verif: ${rvm.idUser}")
                }
                else {
                    Log.d("JB", "Erreur!")
                }
            }
            else {
                rvm.identifiant.value=""
                rvm.password.value=""
                rvm.confirmer_password.value=""
                rvm.confirmpasswordErrMsg.value=""
                rvm.identifiantErrMsg.value=""
                rvm.passwordErrMsg.value=""
                rvm.errormessage=true
            }
        }
    },
        enabled = rvm.isEnabledRegisterButtonCreer.value, modifier = Modifier.padding(10.dp)
    ){
        Text("Créer un profil")
    }
}

@Composable
fun RevenirConnexion(
    rvm: BddViewModel,
) {
    val coroutineScope = rememberCoroutineScope()

    Button(onClick = {
        coroutineScope.launch {
            rvm.screenconnexion=true
            rvm.screenfavoris=false
            rvm.screencree_profil=false
            rvm.identifiant.value=""
            rvm.password.value=""
            rvm.confirmer_password.value=""

            rvm.confirmpasswordErrMsg.value=""
            rvm.identifiantErrMsg.value=""
            rvm.passwordErrMsg.value=""
            rvm.errormessage=false
        }
    },
        enabled = true, modifier = Modifier.padding(10.dp)
    ){
        Text("Menu de Connexion")
    }
}