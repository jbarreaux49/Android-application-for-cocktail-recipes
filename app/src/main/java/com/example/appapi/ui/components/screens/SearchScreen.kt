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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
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
            categories()
            Spacer(modifier = Modifier.size(space))
            highlightedCocktail(viewModel = viewModel)
        }
    }
}