package com.example.appapi.ui.components.screens

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.appapi.BddViewModel
import com.example.appapi.CocktailsViewModel
import com.example.appapi.R
import com.example.appapi.accentColor
import com.example.appapi.data.repository.FakeRepository
import com.example.appapi.ui.components.accountName
import com.example.appapi.ui.components.searchBar
import com.example.appapi.ui.components.stars

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun HomeScreen(navController: NavHostController, viewModel: CocktailsViewModel, rvm: BddViewModel){
    val space = 10.dp
    val keyboardController = LocalSoftwareKeyboardController.current
    val loc= LocalFocusManager.current

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .pointerInput(Unit) {
                    detectTapGestures { offset ->
                        keyboardController?.hide()
                        loc.clearFocus()
                    }
                }
        ) {
            accountName(rvm)
            searchBar(navController,viewModel)
            Spacer(modifier = Modifier.size(space))
            categories(viewModel)
            Spacer(modifier = Modifier.size(space))
            highlightedCocktail(navController = navController, viewModel = viewModel)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val fakeBddViewModel = BddViewModel(FakeRepository())
    fakeBddViewModel.cocktailUser.name = ""
    fakeBddViewModel.connecte = false
    val fakeViewModel = CocktailsViewModel()
    HomeScreen(navController = rememberNavController(), viewModel = fakeViewModel,fakeBddViewModel)
}

@Composable
fun categories(viewModel: CocktailsViewModel){
    val spaceBetween = 10.dp
    val fontSize = 18.sp
    Column (){
        Row (
            modifier = Modifier
                .fillMaxWidth()
                .height(45.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        )
        {//Avec compose impossible de faire des sous fonctions à cause de weight
            Button(
                onClick = {
                    Log.d("TAG", String.format("categoryButton : %s", "Alcoholic"))
                    viewModel.text.value="Filter:Alcoholic"
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(245,187,65)),
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = "Alcoholic",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = fontSize
                )
            }

            Spacer(modifier = Modifier.width(spaceBetween))

            Button(
                onClick = {
                    Log.d("TAG", String.format("categoryButton : %s", "Coffe/Tea"))
                    viewModel.text.value="Filter:Ordinary_Drink"
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(102,190,85)),
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = "Ordinary_Drink",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = fontSize
                )
            }

        }

        Spacer(modifier = Modifier.height(spaceBetween))

        Row (
            modifier = Modifier
                .fillMaxWidth()
                .height(45.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ){
            Button(
                onClick = {
                    Log.d("TAG", String.format("categoryButton : %s", "Soft"))
                    viewModel.text.value="Filter:Soft"
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(111,197,235)),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = "Soft",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = fontSize
                )
            }

            Spacer(modifier = Modifier.width(spaceBetween))

            Button(
                onClick = {
                    Log.d("TAG", String.format("categoryButton : %s", "Shot"))
                    viewModel.text.value="Filter:Cocktail"
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = "Cocktail",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = fontSize
                )
            }
        }
    }
}

@Composable
fun highlightedCocktail(navController: NavHostController, viewModel: CocktailsViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
    ) {
        Text(
            text = "Cocktail of the moment",
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Spacer(modifier = Modifier.size(10.dp))
        //Compute elements of a bigcard
        val cocktail = viewModel.random
        val firstCocktail = cocktail.value.drinks.firstOrNull()
        if (firstCocktail != null) {
            val firstCocktail_string = firstCocktail?.strDrinkThumb
            val firstCokctail_preview= "$firstCocktail_string/preview" ?: ""
            val firstCocktail_difficulty = firstCocktail.computeDifficulty()
            Log.d("SAM", "highlightedCocktail: ${firstCocktail_difficulty}")
            Box(modifier = Modifier.
                clickable {
                    val idDrink = firstCocktail.idDrink
                    navController.navigate("recipe/$idDrink")
                }
            ){
                bigCard(imageUrl = firstCokctail_preview, textName = firstCocktail.strDrink, textCategory = "${firstCocktail.strCategory}", difficulty = firstCocktail_difficulty, date = "${firstCocktail.dateModified}",viewModel, id = firstCocktail.idDrink)
            }
        }
    }
}

/*
@Preview(showBackground = true)
@Composable
fun bigCardPreview(){
    var imageUrl = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview"
    var textName = "Christmas Mojito"
    var textCategory = "Cocktail glass"
    var difficulty = 2
    var date = "15-10-2022"
    bigCard(imageUrl = imageUrl, textName = textName, textCategory = textCategory, difficulty = difficulty, date = date)
}
*/


@Composable
fun bigCard(
    imageUrl: String?, textName: String, textCategory: String, difficulty: Int, date: String,
    viewModel: CocktailsViewModel,
    id: String
) {
    val configuration = LocalConfiguration.current
    val screenWidth: Dp = configuration.screenWidthDp.dp
    val fontSize = 20.sp

    Column(
        modifier = Modifier
            .border(
                BorderStroke(1.dp, Color(231, 231, 231)),
                shape = RoundedCornerShape(18.dp)
            )
            .fillMaxWidth()
            .fillMaxHeight(0.9f)
            .shadow(5.dp, RoundedCornerShape(18.dp))
            .background(Color.White, RoundedCornerShape(18.dp))
    ) {
        //The image
        Box(
            modifier = Modifier
                .border(
                    BorderStroke(1.dp, Color(231, 231, 231)),
                    shape = RoundedCornerShape(18.dp)
                )
                .fillMaxWidth()
                .weight(1f) // Utiliser weight au lieu de height
        ) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageUrl)
                    .crossfade(true)
                    .build(),
                placeholder = painterResource(R.drawable.search),
                contentDescription = stringResource(R.string.app_name),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
            )
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 40.dp, vertical = 10.dp)
                .fillMaxWidth()
        ) {
            Text(
                text = textName,
                fontWeight = FontWeight.Bold,
                fontSize = fontSize,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = textCategory,
                fontSize = fontSize,
                style = MaterialTheme.typography.bodyLarge
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                stars(29.dp, difficulty, accentColor)
                Text(
                    text = date,
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Gray,
                    fontSize = fontSize.times(0.8),
                )
            }
        }
    }
}
