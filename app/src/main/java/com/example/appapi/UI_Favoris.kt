package com.example.appapi

import android.content.Context
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ShowEcranFavoris(rvm: BddViewModel) {
    val context = LocalContext.current
    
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
                    color=accentColor,
                    fontFamily = FontFamily(Font(R.font.sfpro)),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 25.sp
                ),
                modifier = Modifier.align(Alignment.Start)
            )

            Row {
                ShowButton4(rvm = rvm)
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