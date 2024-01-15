package com.example.appapi.ui.components.screens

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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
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
import com.example.appapi.previousDestination
import com.example.appapi.ui.components.Content
import com.example.appapi.ui.components.accountName
import com.example.appapi.ui.components.searchBar
import com.example.appapi.ui.components.stars


@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun Search(navController: NavHostController, viewModel: CocktailsViewModel,rvm: BddViewModel){
    val space = 10.dp
    Content{
        accountName(rvm)
        searchBar(navController,viewModel)
        Spacer(modifier = Modifier.size(space))
        feed(navController = navController, viewModel = viewModel, isGrid = viewModel.isGrid)
    }
}

@Preview(showBackground = true)
@Composable
fun SearchPreviewGrid() {
    val fakeBddViewModel = BddViewModel(FakeRepository())
    fakeBddViewModel.cocktailUser.name = ""
    fakeBddViewModel.connecte = false
    val fakeViewModel = CocktailsViewModel()
    Search(navController = rememberNavController(), viewModel = fakeViewModel,fakeBddViewModel)
}

@Preview(showBackground = true)
@Composable
fun SearchPreviewList() {
    val fakeBddViewModel = BddViewModel(FakeRepository())
    fakeBddViewModel.cocktailUser.name = ""
    fakeBddViewModel.connecte = false
    val fakeViewModel = CocktailsViewModel()
    Search(navController = rememberNavController(), viewModel = fakeViewModel,fakeBddViewModel)
}

//TODO Move it to Shared when design is finished
//TODO Replace smallCardPreview with smallCardPreview + data and use lazy column
@Composable
fun feed(navController : NavHostController, viewModel: CocktailsViewModel, isGrid: MutableState<Boolean>){
    viewModel.cocktails.value.drinks.forEachIndexed { index, cocktail ->
        if (isGrid.value) {
            var size = 1f
            if (index % 2 == 0) {
                if (index + 1 < viewModel.cocktails.value.drinks.size) {
                    size = 1f
                } else {
                    size = 0.5f
                }
                var filter=""
                if(viewModel.text.value=="Filter:Alcoholic") {
                    filter="Alcoholic"
                }
                else if(viewModel.text.value=="Filter:Soft"){
                    filter="Soft"
                }
                else if(viewModel.text.value=="Filter:Cocktail"){
                    filter="Cocktail"
                }
                else if(viewModel.text.value=="Filter:Ordinary_Drink"){
                    filter="Ordinary_Drink"
                }
                else filter=""
                Column(modifier = Modifier.fillMaxWidth(size)) {
                    Button(onClick = {
                        previousDestination(navController, viewModel)
                    }) {
                        Text(text = "back")
                    }
                    Row() {
                        val cocktailLeft = viewModel.cocktails.value.drinks[index]
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    val idDrink = viewModel.cocktails.value.drinks[index].idDrink
                                    navController.navigate("recipe/$idDrink")
                                }
                        ) {
                            if(filter=="") {
                                smallCard(
                                    "${viewModel.cocktails.value.drinks[index].strDrinkThumb}/preview",
                                    textName = viewModel.cocktails.value.drinks[index].strDrink,
                                    glass = "${viewModel.cocktails.value.drinks[index].strCategory}",
                                    difficulty = cocktail.computeDifficulty(),
                                    date = "${viewModel.cocktails.value.drinks[index].dateModified}"
                                )
                            }
                            else {
                                smallCard(
                                    "${viewModel.cocktails.value.drinks[index].strDrinkThumb}/preview",
                                    textName = viewModel.cocktails.value.drinks[index].strDrink,
                                    glass = filter,
                                    difficulty = null,
                                    date = null
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(10.dp))
                        if (index + 1 < viewModel.cocktails.value.drinks.size) {
                            val cocktailRight = viewModel.cocktails.value.drinks[index + 1]
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable {
                                        viewModel.screen_infosearch = true
                                        viewModel.getByID(viewModel.cocktails.value.drinks[index + 1].idDrink)
                                    }
                            ) {
                                if(filter=="") {
                                    smallCard(
                                        "${viewModel.cocktails.value.drinks[index + 1].strDrinkThumb}/preview",
                                        textName = viewModel.cocktails.value.drinks[index + 1].strDrink,
                                        glass = "${viewModel.cocktails.value.drinks[index + 1].strCategory}",
                                        difficulty = cocktail.computeDifficulty(),
                                        date = "${viewModel.cocktails.value.drinks[index + 1].dateModified}"
                                    )
                                } else {
                                    smallCard(
                                        "${viewModel.cocktails.value.drinks[index + 1].strDrinkThumb}/preview",
                                        textName = viewModel.cocktails.value.drinks[index + 1].strDrink,
                                        glass = filter,
                                        difficulty = null,
                                        date = null
                                    )
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
            }
        } else {
            var filter=""
            if(viewModel.text.value=="Filter:Alcoholic") {
                filter="Alcoholic"
            }
            else if(viewModel.text.value=="Filter:Soft"){
                filter="Soft"
            }
            else if(viewModel.text.value=="Filter:Cocktail"){
                filter="Cocktail"
            }
            else if(viewModel.text.value=="Filter:Ordinary_Drink"){
                filter="Ordinary_Drink"
            }
            else filter=""
            if(filter=="") {
                largeCard(
                    imageUrl = "${cocktail.strDrinkThumb}/preview",
                    textName = cocktail.strDrink,
                    textCategory = "${cocktail.strCategory}",
                    difficulty = cocktail.computeDifficulty(),
                    date = "${cocktail.dateModified}",
                    textIngredients = cocktail.getIngredients()
                        .joinToString(separator = "\n") { "· $it" }
                )
            } else {
                largeCard(
                    imageUrl = "${cocktail.strDrinkThumb}/preview",
                    textName = cocktail.strDrink,
                    textCategory = filter,
                    difficulty = null,
                    date = null,
                    textIngredients = cocktail.getIngredients()
                        .joinToString(separator = "\n") { "· $it" }
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun smallCard(imageUrl : String?, textName : String, glass : String, difficulty : Int?, date: String?) {
    val configuration = LocalConfiguration.current
    val screenWidth: Dp = configuration.screenWidthDp.dp
    val fontSize = 12.sp

    Column(
        modifier = Modifier
            .border(
                BorderStroke(1.dp, Color(231, 231, 231)),
                shape = RoundedCornerShape(18.dp)
            )
            .fillMaxWidth(1f)
            .shadow(5.dp, RoundedCornerShape(18.dp))
            .background(Color.White, RoundedCornerShape(18.dp)),

    ) {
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
                .border(
                    BorderStroke(1.dp, Color(231, 231, 231)),
                    shape = RoundedCornerShape(18.dp)
                )
                .aspectRatio(0.88f)
                .shadow(5.dp, RoundedCornerShape(18.dp))
                .background(Color.White, RoundedCornerShape(18.dp)),
        )

        Column(
            modifier = Modifier.padding(
                start = 10.dp,
                end = 10.dp,
                top = 10.dp,
                bottom = 2.dp
            )
        ) {
            Text(
                text = textName,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyLarge,
                fontSize = fontSize
            )
            Text(
                text = glass,
                style = MaterialTheme.typography.bodyLarge,
                fontSize = fontSize
            )
            Spacer(modifier = Modifier.size(5.dp))
            if (difficulty != null) {
                stars(16.dp, difficulty, accentColor)
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                if (date != null) {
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
}

@Preview(showBackground = true, widthDp = 177)
@Composable
fun smallCardPreview(){
    var imageUrl = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview"
    var textName = "Christmas Mojito"
    var textCategory = "Cocktail glass"
    var difficulty = 2
    var date = "15-10-2022"
    smallCard(imageUrl = imageUrl, textName = textName, glass = textCategory, difficulty = difficulty, date= date)
}

@Composable
fun largeCard(imageUrl : String?, textName : String, textCategory : String, textIngredients : String = "", difficulty : Int?, date: String?) {
    val configuration = LocalConfiguration.current
    val screenWidth: Dp = configuration.screenWidthDp.dp
    val fontSize = 12.sp

    Box(
        modifier = Modifier
            .border(
                BorderStroke(1.dp, Color(231, 231, 231)),
                shape = RoundedCornerShape(18.dp)
            )
            .shadow(5.dp, RoundedCornerShape(18.dp))
            .background(Color.White)
            .aspectRatio(1.77f)
    ) {
        Row {
            //The image
            Box(
                modifier = Modifier
                    .border(
                        BorderStroke(1.dp, Color(231, 231, 231)),
                        shape = RoundedCornerShape(18.dp)
                    )
                    .shadow(5.dp, RoundedCornerShape(18.dp))
                    .background(Color.White, RoundedCornerShape(18.dp))
                    .weight(2f)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(imageUrl)
                        .crossfade(true)
                        .build(),
                    placeholder = painterResource(R.drawable.search),
                    contentDescription = stringResource(R.string.app_name),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            //Text
            Column(
                modifier = Modifier
                    .padding(
                        start = 10.dp,
                        end = 10.dp,
                        top = 10.dp,
                        bottom = 2.dp
                    )
                    .fillMaxWidth(0.3f)
            ) {
                Text(
                    text = textName,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = fontSize
                )
                Text(
                    text = textCategory,
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = fontSize
                )
                Spacer(modifier = Modifier.size(5.dp))
                //Ingredients
                Box(modifier = Modifier
                    .fillMaxHeight(0.75f)
                    .fillMaxWidth()){
                    Text(
                        text = textIngredients,
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize = fontSize,
                        lineHeight = 13.sp,
                    )
                }
                Spacer(modifier = Modifier.size(5.dp))
                if (difficulty != null) {
                    stars(16.dp, difficulty, accentColor)
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    if (date != null) {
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
    }
}

@Preview(showBackground = true, widthDp = 361, heightDp = 203)
@Composable
fun largeCardPreview(){
    var imageUrl = "https://www.thecocktaildb.com/images/media/drink/5noda61589575158.jpg/preview"
    var textName = "Christmas Mojito"
    var textCategory = "Cocktail glass"
    var difficulty = 2
    var date = "15-10-2022"
    var textIngredients = "- Rhum\n- Lemon\n- Coke"
    largeCard(imageUrl = imageUrl, textName = textName, textCategory = textCategory, textIngredients = textIngredients, difficulty = difficulty, date= date)
}