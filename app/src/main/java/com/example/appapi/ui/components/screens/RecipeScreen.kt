package com.example.appapi.ui.components.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.appapi.BddViewModel
import com.example.appapi.Cocktail
import com.example.appapi.CocktailsViewModel
import com.example.appapi.R
import com.example.appapi.accentColor
import com.example.appapi.data.model.Fav
import com.example.appapi.data.repository.FakeRepository
import com.example.appapi.ui.components.stars
import kotlinx.coroutines.launch

// Change between recipe, reload all components due to mvvm
@Composable
fun RecipeScreen(navController: NavHostController, viewModel: CocktailsViewModel, rvm: BddViewModel){
    val coroutineScope = rememberCoroutineScope()
    var cocktail : Cocktail? = null
    if(viewModel.screen_infohome) {
        cocktail= viewModel._selectedCocktailhome.value.drinks.firstOrNull()
    }
    else if(viewModel.screen_infofav) {
        cocktail= viewModel._selectedCocktailfav.value.drinks.firstOrNull()
    }
    else if (viewModel.screen_infosearch) {
        cocktail= viewModel._selectedCocktailsearch.value.drinks.firstOrNull()
    }
    var id_cocktail="0"
    if(cocktail!=null) {
        id_cocktail = cocktail.idDrink
    }
    val imageUrl = "${cocktail?.strDrinkThumb}/preview"
    val name = "${cocktail?.strDrink}"
    val category = "${cocktail?.strCategory}"
    val glass = "${cocktail?.strGlass}"
    val difficulty = cocktail?.computeDifficulty() ?: 0
    val date = "${cocktail?.dateModified}"
    // List of (ingredient,measure)
    val ingredients: List<Pair<String, String>> = (cocktail?.getIngredients() ?: emptyList()) zip (cocktail?.getMeasures() ?: emptyList())
    val instructions = "${cocktail?.strInstructions}"
    val spaceBetween = 10.dp

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column (
            modifier = Modifier
                .fillMaxWidth(0.95f),
        ){
            Row {
                Button(onClick = {
                    if(viewModel.screen_infohome) {
                        viewModel.screen_infohome=false
                    }
                    else if(viewModel.screen_infofav) {
                        viewModel.screen_infofav=false
                    }
                    else if (viewModel.screen_infosearch) {
                        viewModel.screen_infosearch=false
                    }
                }) {
                    Text(text = "Retour")
                }

                if(!viewModel.screen_infofav) {
                    Button(onClick = {
                        if(rvm.isConnected()) {
                            var fav = Fav(rvm.idUser, name=name, id_cocktail = id_cocktail, adresseimage = imageUrl, date = date, categorie = category, difficulte = difficulty)
                            coroutineScope.launch {
                                rvm.addFav(fav)
                            }
                        }
                        else {
                            navController.navigate("favorites")
                            viewModel.verifconnexion = true
                        }
                    }) {
                        Text(text = "Addtest")
                    }
                }
            }
            Row(
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.79f)
                        .border(
                            BorderStroke(1.dp, Color(231, 231, 231)),
                            shape = RoundedCornerShape(18.dp)
                        )
                        .background(Color.White, RoundedCornerShape(18.dp)),
                ) {
                    RecipePicture(navController, viewModel, rvm)
                }
                Spacer(modifier = Modifier.size(spaceBetween))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .aspectRatio(0.79f)
                        .background(Color(246, 246, 246, 255), RoundedCornerShape(18.dp))
                ) {
                    RecipeInfo(name, glass, difficulty, date, category)
                }
            }
            Spacer(modifier = Modifier.size(spaceBetween))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(246, 246, 246, 255), RoundedCornerShape(18.dp))
            ) {
                RecipeIngredient(ingredients)
            }
            Spacer(modifier = Modifier.size(spaceBetween))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(246, 246, 246, 255), RoundedCornerShape(18.dp))
            ) {
                RecipeInstructions(instructions)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecipePreview(){
    val fakeBddViewModel = BddViewModel(FakeRepository())
    fakeBddViewModel.cocktailUser.name = ""
    fakeBddViewModel.connecte = false
    val testCocktail = Cocktail(
        idDrink = "1",
        strDrink = "Test Cocktail",
        strDrinkAlternate = "Alternate Test Cocktail",
        strTags = "Test, Tags",
        strVideo = "https://www.youtube.com/watch?v=test",
        strCategory = "Test Category",
        strIBA = "Test IBA",
        strAlcoholic = "Alcoholic",
        strGlass = "Test Glass",
        strInstructions = "Mix it well!",
        strInstructionsES = "Mezcla bien!",
        strInstructionsDE = "Gut mischen!",
        strInstructionsFR = "Bien mélanger!",
        strInstructionsIT = "Mescolare bene!",
        strInstructionsZH_HANS = "搅拌均匀！",
        strInstructionsZH_HANT = "攪拌均勻！",
        strDrinkThumb = "https://example.com/test.jpg",
        strIngredient1 = "Ingredient1",
        strIngredient2 = "Ingredient2",
        strIngredient3 = "",
        strIngredient4 = "",
        strIngredient5 = "",
        strIngredient6 = "",
        strIngredient7 = "",
        strIngredient8 = "",
        strIngredient9 = "",
        strIngredient10 = "",
        strIngredient11 = "",
        strIngredient12 = "",
        strIngredient13 = "",
        strIngredient14 = "",
        strIngredient15 = "",
        strMeasure1 = "Measure1",
        strMeasure2 = "Measure2",
        strMeasure3 = "",
        strMeasure4 = "",
        strMeasure5 = "",
        strMeasure6 = "",
        strMeasure7 = "",
        strMeasure8 = "",
        strMeasure9 = "",
        strMeasure10 = "",
        strMeasure11 = "",
        strMeasure12 = "",
        strMeasure13 = "",
        strMeasure14 = "",
        strMeasure15 = "",
        strImageSource = "Image Source",
        strImageAttribution = "Image Attribution",
        strCreativeCommonsConfirmed = "Yes",
        dateModified = "2024-01-14"
    )
    val fakeViewModel = CocktailsViewModel()
    //fakeViewModel.selectedCocktail.value.drinks.firstOrNull()= testCocktail
    RecipeScreen(navController = rememberNavController(), viewModel = fakeViewModel, rvm =fakeBddViewModel)
}

@Composable
fun RecipePicture(navController: NavHostController, viewModel: CocktailsViewModel, bddViewModel: BddViewModel){
    //Todo
    var cocktail : Cocktail? = null
    if(viewModel.screen_infohome) {
        cocktail= viewModel._selectedCocktailhome.value.drinks.firstOrNull()
    }
    else if(viewModel.screen_infofav) {
        cocktail= viewModel._selectedCocktailfav.value.drinks.firstOrNull()
    }
    else if (viewModel.screen_infosearch) {
        cocktail= viewModel._selectedCocktailsearch.value.drinks.firstOrNull()
    }
    var id_cocktail="0"
    if(cocktail!=null) {
        id_cocktail = cocktail.idDrink
    }
    val imageUrl = "${cocktail?.strDrinkThumb}/preview"
    //The image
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
            .background(Color.White, RoundedCornerShape(18.dp))
            .border(
                BorderStroke(1.dp, Color(231, 231, 231)),
                shape = RoundedCornerShape(18.dp)
            )
            .shadow(5.dp, RoundedCornerShape(18.dp))
    )
    //backAndFavButtons()
}

@Preview(showBackground = true, widthDp = 184, heightDp = 232)
@Composable
fun PreviewRecipePicture(){
    //RecipePicture(imageUrl = "url")
}

@Composable
fun RecipeInfo(name : String, glass:String, difficulty:Int, date:String, category:String){
    val fontSize = 16.sp
    Column(
        modifier = Modifier
            .padding(
                14.dp
            )
    ){
        Text(
            text = name,
            fontWeight = FontWeight.ExtraBold,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = fontSize
        )
        Text(
            text = glass,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = fontSize
        )
        Spacer(modifier = Modifier.size(5.dp))
        stars(19.dp, difficulty, accentColor)
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            Text(
                text = date,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                fontSize = fontSize.times(0.7),
            )
        }
        Column (
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Bottom
        ){
            Button(
                onClick = {},
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(111,197,235)),
                modifier = Modifier.fillMaxWidth()
            ){
                Text(
                    text = "Soft",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = fontSize
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 184, heightDp = 232)
@Composable
fun PreviewRecipeInfo(){
    RecipeInfo(name = "Long Vodka", glass = "Long glass", difficulty = 2, date="15-12-2020", category = "OrdinaryDrink")
}

@Composable
fun RecipeIngredient(ingredients: List<Pair<String, String>>){
    val fontSize = 16.sp
    val spaceBetween = 5.dp

    Column(
        Modifier
            .padding(14.dp)
    ){
        Text(
            text = "Ingredients.",
            fontWeight = FontWeight.ExtraBold,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = fontSize
        )
        Spacer(modifier = Modifier.size(spaceBetween))
        LazyColumn {
            var index = 0
            items(ingredients) { (ingredient, measure) ->
                Row (
                    verticalAlignment = Alignment.CenterVertically
                ){

                    Text(
                        text = measure,
                        modifier = Modifier
                            .background(accentColor, shape = RoundedCornerShape(16.dp))
                            .padding(
                                start = 15.dp,
                                top = 10.dp,
                                end = 15.dp,
                                bottom = 10.dp

                            ),
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize= fontSize,
                        color = Color.White,


                        )
                    Spacer(modifier = Modifier.size(spaceBetween))
                    Text(
                        text = ingredient,
                        modifier = Modifier
                            .background(Color.White, shape = RoundedCornerShape(16.dp))
                            .padding(
                                start = 15.dp,
                                top = 10.dp,
                                end = 15.dp,
                                bottom = 10.dp

                            )
                            .fillMaxWidth(),
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize= fontSize,
                    )
                }

                //Spacer between but not at the end
                if (index < ingredients.size - 1) {
                    Spacer(modifier = Modifier.size(spaceBetween))
                }
                index += 1
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 364)
@Composable
fun PreviewRecipeIngredients(){
    val i1 = Pair<String,String>("Vodka", "5cl")
    val i2 = Pair<String,String>("Lemon", "1/2")
    val i3 = Pair<String,String>("Angostura bitter", "4 dashes")
    val ingredients = listOf(i1, i2, i3)
    RecipeIngredient(ingredients = ingredients)
}

@Composable
fun RecipeInstructions(instructions : String){
    val fontSize = 16.sp
    val spaceBetween = 5.dp
    Column(
        Modifier
            .padding(14.dp)
    ){
        Text(
            text = "Instructions.",
            fontWeight = FontWeight.ExtraBold,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = fontSize
        )
        Spacer(modifier = Modifier.size(spaceBetween))
        Text(
            text = instructions,
            modifier = Modifier
                .background(Color.White, shape = RoundedCornerShape(16.dp))
                .padding(
                    start = 15.dp,
                    top = 10.dp,
                    end = 15.dp,
                    bottom = 10.dp

                )
                .fillMaxWidth(),
            style = MaterialTheme.typography.bodyLarge,
            fontSize= fontSize,
        )
    }
}


