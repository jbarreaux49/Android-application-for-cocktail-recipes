package com.example.appapi.ui.components.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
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
import com.example.appapi.Cocktail
import com.example.appapi.CocktailsViewModel
import com.example.appapi.R
import com.example.appapi.accentColor
import com.example.appapi.data.repository.FakeRepository
import com.example.appapi.routeFavorites
import com.example.appapi.routeRecipe
import com.example.appapi.ui.components.Content
import com.example.appapi.ui.components.pictureColorMatrix
import com.example.appapi.ui.components.stars

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun Search(navController: NavHostController, viewModel: CocktailsViewModel,bddViewModel: BddViewModel){
    val space = 10.dp
    Content(navController = navController, viewModel = viewModel, bddViewModel = bddViewModel, containLazyColumn = true){
        Spacer(modifier = Modifier.size(space))
        feed(navController = navController, viewModel = viewModel, bddViewModel = bddViewModel, isGrid = viewModel.isGrid)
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
            colorFilter =  ColorFilter.colorMatrix(ColorMatrix(pictureColorMatrix))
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

@Composable
fun largeCard(imageUrl : String?, textName : String, textCategory : String, textIngredients : String = "", difficulty : Int?, date: String) {
    val fontSize = 12.sp
    val dateDay = date.split(" ")[0]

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
                    modifier = Modifier.fillMaxSize(),
                    colorFilter =  ColorFilter.colorMatrix(ColorMatrix(pictureColorMatrix))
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
                    Text(
                        text = dateDay,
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

//TODO Move it to Shared when design is finished
//TODO Replace smallCardPreview with smallCardPreview + data and use lazy column
@Composable
fun feed(navController : NavHostController, viewModel: CocktailsViewModel, bddViewModel: BddViewModel, isGrid: MutableState<Boolean>){
    var cocktailsToDisplay : List<Cocktail>
    if (navController.currentDestination?.route == routeFavorites){
        cocktailsToDisplay = viewModel.cocktails.value.drinks
    }
    else{
        cocktailsToDisplay = viewModel.cocktails.value.drinks
    }
    
    if (cocktailsToDisplay.isNotEmpty()) {
        LazyColumn {
            itemsIndexed(cocktailsToDisplay) { index, cocktail ->
                if (isGrid.value) {
                    var size = 1f
                    if (index % 2 == 0) {
                        if (index + 1 < cocktailsToDisplay.size) {
                            size = 1f
                        } else {
                            size = 0.5f
                        }
                        var filter = ""
                        if (viewModel.searchBarInput.value == "Filter:Alcoholic") {
                            filter = "Alcoholic"
                        } else if (viewModel.searchBarInput.value == "Filter:Soft") {
                            filter = "Soft"
                        } else if (viewModel.searchBarInput.value == "Filter:Cocktail") {
                            filter = "Cocktail"
                        } else if (viewModel.searchBarInput.value == "Filter:Ordinary_Drink") {
                            filter = "Ordinary_Drink"
                        } else filter = ""
                        Column(modifier = Modifier.fillMaxWidth(size)) {
                            Row() {
                                val cocktailLeft = cocktailsToDisplay[index]
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable {
                                            viewModel.selectedCocktail = cocktailLeft
                                            navController.navigate("${routeRecipe}/-1")//Write "/-1"  due to not usefully to get id through API cause we already had Cocktail under our mouse
                                            /*val idDrink = cocktailLeft.idDrink//TODO Attention si on fait ça et que c'est pas des cocktail ça va pas fonctionner dans le reciepe, faut gerer les Faux cocktails
                                        navController.navigate("recipe/$idDrink")*///TODO Repasser en mode viewmodel pour connaitre l'ensembles des infos de celui selectionné direct. Mais pour les ID stoqué (Fav) ou Obtenue (Categories) On va les call API 2 par secondes et les charger au fur et à mesure
                                        }
                                ) {
                                    if (filter == "") {
                                        smallCard(
                                            "${cocktailLeft.strDrinkThumb}/preview",
                                            textName = cocktailLeft.strDrink,
                                            glass = "${cocktailLeft.strCategory}",
                                            difficulty = cocktailLeft.computeDifficulty(),
                                            date = "${cocktailLeft.dateModified}"
                                        )
                                    } else {
                                        smallCard(
                                            "${cocktailLeft.strDrinkThumb}/preview",
                                            textName = cocktailLeft.strDrink,
                                            glass = filter,
                                            difficulty = null,
                                            date = null
                                        )
                                    }
                                }
    
                                Spacer(modifier = Modifier.width(10.dp))
                                if (index + 1 < cocktailsToDisplay.size) {
                                    val cocktailRight = cocktailsToDisplay[index + 1]
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable {
                                                viewModel.selectedCocktail = cocktailRight
                                                navController.navigate("${routeRecipe}/-1")
                                                /*val idDrink = cocktailRight.idDrink
                                            navController.navigate("recipe/$idDrink")*/
                                            }
                                    ) {
                                        if (filter == "") {
                                            smallCard(
                                                "${cocktailRight.strDrinkThumb}/preview",
                                                textName = cocktailRight.strDrink,
                                                glass = "${cocktailRight.strCategory}",
                                                difficulty = cocktailRight.computeDifficulty(),
                                                date = "${cocktailRight.dateModified}"
                                            )
                                        } else {
                                            smallCard(
                                                "${cocktailRight.strDrinkThumb}/preview",
                                                textName = cocktailRight.strDrink,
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
                    var filter = ""
                    if (viewModel.searchBarInput.value == "Filter:Alcoholic") {
                        filter = "Alcoholic"
                    } else if (viewModel.searchBarInput.value == "Filter:Soft") {
                        filter = "Soft"
                    } else if (viewModel.searchBarInput.value == "Filter:Cocktail") {
                        filter = "Cocktail"
                    } else if (viewModel.searchBarInput.value == "Filter:Ordinary_Drink") {
                        filter = "Ordinary_Drink"
                    } else filter = ""
                    if (filter == "") {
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
                            date = "",
                            textIngredients = cocktail.getIngredients()
                                .joinToString(separator = "\n") { "· $it" }
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }
            }
        }
    } else {
        Column (
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ){
            Icon(
                painter = painterResource(id = R.drawable.cocktailglass),
                contentDescription = "cocktail glass",
                tint = Color.Gray,
                modifier = Modifier
                    .rotate(180f)
                    .size(70.dp)
            )
            Spacer(modifier = Modifier.size(20.dp))
            Text(
                text = "Empty glasses, full confusion!",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.Gray,
                fontSize = 20.sp,
            )
            Spacer(modifier = Modifier.size(90.dp))//Space of Navbar
        }
    }
}