package com.example.appapi.ui.components.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.appapi.CocktailsViewModel
import com.example.appapi.ui.components.searchBar

@Composable
fun Search(navController: NavHostController, viewModel: CocktailsViewModel){
    val space = 10.dp
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.95f)
        ) {
            accountName()
            searchBar()
            Spacer(modifier = Modifier.size(space))
            Spacer(modifier = Modifier.size(space))
            //TODO Faire la suite
            //feed(viewModel = viewModel)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SearchPreview() {
    val fakeViewModel = CocktailsViewModel()
    Home(navController = rememberNavController(), viewModel = fakeViewModel)
}

