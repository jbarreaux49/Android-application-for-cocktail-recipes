package com.example.appapi.ui.components

import LoadingIndicator
import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.appapi.BddViewModel
import com.example.appapi.Cocktail
import com.example.appapi.Cocktails
import com.example.appapi.CocktailsViewModel
import com.example.appapi.Converters
import com.example.appapi.R
import com.example.appapi.accentColor
import com.example.appapi.data.repository.FakeRepository
import com.example.appapi.previousDestination
import com.example.appapi.routeFavorites
import com.example.appapi.routeRecipe
import com.example.appapi.routeSearch
import com.example.appapi.ui.components.screens.largeCard
import com.example.appapi.ui.components.screens.smallCard
import kotlinx.coroutines.launch

//Globally needed variables
val prefixCategory = "Category:"
val prefixAlcoholic = "Alcoholic:"
val pictureColorMatrix = floatArrayOf(
    1.2f, 0.0f, 0.0f, 0.0f, 10f,
    0.0f, 1.2f, 0.0f, 0.0f, 10f,
    0.0f, 0.0f, 1.2f, 0.0f, 10f,
    0.0f, 0.0f, 0.0f, 1.0f, 0.0f
)

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun searchBar(navController: NavHostController,cocktailsViewModel: CocktailsViewModel) {
    val loc= LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    val iconResource = if (!cocktailsViewModel.isGrid.value) {
        R.drawable.list
    } else {
        R.drawable.grid_three
    }

    Row(
        modifier = Modifier
            .border(
                BorderStroke(1.dp, Color(231, 231, 231)),
                shape = RoundedCornerShape(8.dp)
            )
            .height(54.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BasicTextField(
            maxLines = 1,
            value = cocktailsViewModel.searchBarInput.value,
            onValueChange = {
                if (it.length <= 25) {
                    cocktailsViewModel.searchBarInput.value=it
                }
            },
            textStyle = TextStyle(color = Color.Black),
            decorationBox = { innerTextField ->
                if (cocktailsViewModel.searchBarInput.value.isEmpty()) {
                    Row(modifier = Modifier.padding(15.dp)) {
                        Icon(
                            painter = painterResource(id = R.drawable.search),
                            modifier = Modifier.size(20.dp),
                            contentDescription = null,
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.size(4.dp))
                        Text("Search", color = Color.Gray)
                    }
                }//Ne pas mettre de else sinon erreur avec isAttached !!
                Row(modifier = Modifier.padding(15.dp)) {
                    innerTextField()
                    Spacer(modifier = Modifier.size(4.dp))
                }
            },
            modifier = Modifier
                .fillMaxWidth(0.6f)
        )
        IconButton(
            onClick = { cocktailsViewModel.isGrid.value = !cocktailsViewModel.isGrid.value },
            content = {
                Icon(painter = painterResource(id = iconResource),
                    contentDescription = "grid icon",
                    modifier = Modifier
                        .fillMaxSize(0.6f),
                    tint = Color.Gray
                )
            },
            )
        Spacer(modifier = Modifier.size(5.dp))
        Button(
            onClick = {
                keyboardController?.hide()
                loc.clearFocus()
                Log.d("SAM", "searchBar: ${cocktailsViewModel.searchBarInput.value.removePrefix("Filter:")}")
                startSearch(navController, viewModel = cocktailsViewModel)
            },
            shape = RoundedCornerShape(5.dp),
            colors = ButtonDefaults.buttonColors(containerColor = accentColor),
            contentPadding = PaddingValues(0.dp),
            modifier = Modifier.padding(end = 5.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.search),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

fun startSearch(navController : NavHostController, viewModel: CocktailsViewModel){
    var input = viewModel.searchBarInput.value
    if (input.startsWith(prefixCategory)) {
        input = viewModel.searchBarInput.value.removePrefix(prefixCategory)
        viewModel.updateCocktailsUsingCategory(input, prefixCategory)
    }
    else if (input.startsWith(prefixAlcoholic)) {
        input = viewModel.searchBarInput.value.removePrefix(prefixAlcoholic)
        viewModel.updateCocktailsUsingCategory(input, prefixAlcoholic)
    }
    else{
        viewModel.genericfunction(input, "getCocktailsbyName")
    }
    if (navController.currentDestination?.route != "search") {
        navController.navigate(routeSearch)
        viewModel.selectedNavItem = 1//1 is SearchTab Icon in NavBar
    }
}

@Preview(showBackground = true)
@Composable
fun SearchPreview(){
    val fakeviewmodel = CocktailsViewModel()
    val navController: NavHostController = rememberNavController()
    searchBar(navController,cocktailsViewModel = fakeviewmodel)
}

@Composable
fun stars(size : Dp, coloring : Int, color: Color){
    Row{
        repeat(coloring){
            Icon(painter = painterResource(id = R.drawable.star) ,
                contentDescription = null,
                modifier = Modifier.size(size),
                tint = color)
            Spacer(modifier = Modifier.width(size.times(0.2f)))
        }
        repeat((5-coloring)){
            Icon(painter = painterResource(id = R.drawable.star) ,
                contentDescription = null,
                modifier = Modifier.size(size),
                tint = Color.Gray)
            Spacer(modifier = Modifier.width(size.times(0.2f)))
        }
    }
}

//@Preview(showBackground = true)
@Composable
fun accountName(viewModel: CocktailsViewModel, rvm : BddViewModel){//If not connected, show application name
    var textStyle = TextStyle(
    color = accentColor,
    fontFamily = FontFamily(Font(R.font.sfpro)),
    fontWeight = FontWeight.ExtraBold,
    fontSize = 25.sp
    )

    Column {
        Row (
            modifier= Modifier
                .fillMaxWidth()
                .height(40.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (rvm.connecte) {
                Text(
                    text = rvm.cocktailUser.name,
                    style = textStyle
                )
                Spacer(modifier = Modifier.size(2.dp))
                Icon(
                    painter = painterResource(id = R.drawable.chevron_bottom),
                    contentDescription = "ChevronDown",
                    tint = accentColor,
                    modifier = Modifier
                        .aspectRatio(0.5f)
                        .offset(y = 5.dp)
                )
            } else {
                Text(
                    text = "sipology",
                    style = textStyle
                )
            }
            LoadingIndicator(viewModel = viewModel)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AccountNamePreview(){
    val fakeBddViewModel = BddViewModel(FakeRepository())
    fakeBddViewModel.cocktailUser.name = "martine"
    fakeBddViewModel.connecte = true
    accountName(viewModel = CocktailsViewModel(),rvm = fakeBddViewModel)
}

@Preview(showBackground = true)
@Composable
fun AccountNameNotConnectedPreview(){
    val fakeBddViewModel = BddViewModel(FakeRepository())
    fakeBddViewModel.cocktailUser.name = ""
    fakeBddViewModel.connecte = false
    accountName(viewModel = CocktailsViewModel(), rvm = fakeBddViewModel)
}

/**
 * Contain the content and the header (absolute position)
 * WARNING UTILISATION WITH LAZYCOLUMN !
 * @param containLazyColumn true to disable verticalScroll method to scroll on page false by default.
 * Due to Compose limitation : Can't use this technique to scroll if the content contain a LazyColumn (Infinite problem).
 * Note : With compose you already can scroll on Lazycolumn by default
 */
@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun Content(navController:NavHostController, viewModel : CocktailsViewModel, bddViewModel: BddViewModel, containLazyColumn: Boolean = false, content: @Composable (Modifier) -> Unit) {
    val scrollModifier = if (!containLazyColumn) {
        val keyboardController = LocalSoftwareKeyboardController.current
        val loc= LocalFocusManager.current
        Modifier
            .verticalScroll(rememberScrollState())
            .then(
                Modifier.pointerInput(Unit) {
                    detectTapGestures { offset ->
                        keyboardController?.hide()
                        loc.clearFocus()
                    }
                }
            )
    } else {
        Modifier
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = scrollModifier
                .fillMaxWidth(0.95f)
        ) {
            Spacer(modifier = Modifier.size(95.dp))
            content(Modifier)
            Spacer(modifier = Modifier.size(90.dp))
        }
        header(navController,viewModel,bddViewModel)
    }
}

/**
 * Composant of both accountname and searchbar
 */
@Composable
fun header(navController:NavHostController, viewModel:CocktailsViewModel, bddViewModel: BddViewModel){
    Column (
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, shape = RoundedCornerShape(0.dp, 0.dp, 18.dp, 18.dp))
            .padding(bottom = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column (
            modifier= Modifier
                .fillMaxWidth(0.95f)
        ){
            accountName(viewModel, bddViewModel)
            searchBar(navController, viewModel)
        }
    }
}

/**
 * Manage the display of back and fav iconbuttons in cards
 */
@Composable
fun backAndFavButtons(navController: NavHostController, viewModel: CocktailsViewModel, bddViewModel: BddViewModel){
    val coroutineScope = rememberCoroutineScope()
    Row (
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = Modifier
            .fillMaxSize()
            .padding(3.dp)
    ){
        IconButton(
            onClick = { previousDestination(navController, viewModel) },
            content = {
                Icon(painter = painterResource(id = R.drawable.chevron_bottom),
                    contentDescription = "grid icon",
                    modifier = Modifier
                        .fillMaxSize(0.75f)
                        .rotate(90f)
                    ,
                    tint = Color.White
                )
            },
        )
        IconButton(
            onClick = {
                if(bddViewModel.isConnected()) {
                    val selectedCocktail = viewModel.selectedCocktail
                    if (selectedCocktail != null) {
                        val fav = Converters.convertCocktailToFav(selectedCocktail,bddViewModel.idUser)
                        coroutineScope.launch {
                            bddViewModel.addFav(fav)
                        }
                    }
                }
                else{
                    navController.navigate(routeFavorites)
                    viewModel.selectedNavItem=2
                }
            },
            content = {
                Icon(painter = painterResource(id = R.drawable.heart),
                    contentDescription = "grid icon",
                    modifier = Modifier
                        .fillMaxSize(0.75f),
                    tint = Color.White,
                )
            },
        )
    }
}


@SuppressLint("StateFlowValueCalledInComposition")
@Composable
fun feed(navController: NavHostController, viewModel: CocktailsViewModel, bddViewModel: BddViewModel, isGrid: MutableState<Boolean>, showFavorites: Boolean = false) {
    var cocktails: Cocktails
    if (showFavorites) {
        //If we need to show favorites
        if (!bddViewModel.isConnected()){
            navController.navigate(routeFavorites)
            return
        }
        Log.d("FIN","${bddViewModel.ListeFav}")
        //Convert list favorites into list of cocktails
        val listCocktails: List<Cocktail> = bddViewModel.ListeFav.map { fav ->
            Converters.convertFavToCocktail(fav)
        }
        cocktails = Cocktails(listCocktails)
    } else {
        //If search have a category, need to ask for all data
        if (viewModel.searchBarFilterType != ""){
            val state by viewModel.stateFlowCocktails.collectAsState()//Work with all different filters
            cocktails = state
            Log.d("SAM", "feed: cateType : ${viewModel.searchBarFilterType}, catInput: ${viewModel.searchBarInput.value}")
        }
        else{
            cocktails = viewModel.cocktails.value
        }
    }

    val cocktailsToDisplay = cocktails.drinks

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

                        Column(modifier = Modifier.fillMaxWidth(size)) {
                            Row() {
                                val cocktailLeft = cocktailsToDisplay[index]
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clickable {
                                            viewModel.selectedCocktail = cocktailLeft
                                            navController.navigate("$routeRecipe/-1")
                                        }
                                ) {
                                    smallCard(
                                        "${cocktailLeft.strDrinkThumb}/preview",
                                        textName = cocktailLeft.strDrink,
                                        glass = "${cocktailLeft.strCategory}",
                                        difficulty = cocktailLeft.computeDifficulty(),
                                        date = "${cocktailLeft.dateModified}"
                                    )
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                if (index + 1 < cocktailsToDisplay.size) {
                                    val cocktailRight = cocktailsToDisplay[index + 1]
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable {
                                                viewModel.selectedCocktail = cocktailRight
                                                navController.navigate("$routeRecipe/-1")
                                            }
                                    ) {
                                        smallCard(
                                            "${cocktailRight.strDrinkThumb}/preview",
                                            textName = cocktailRight.strDrink,
                                            glass = "${cocktailRight.strCategory}",
                                            difficulty = cocktailRight.computeDifficulty(),
                                            date = "${cocktailRight.dateModified}"
                                        )
                                    }
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                } else {
                    Box(
                        modifier = Modifier
                        .clickable {
                        viewModel.selectedCocktail = cocktailsToDisplay[index]
                        navController.navigate("$routeRecipe/-1")
                    }
                    ) {
                        largeCard(
                            imageUrl = "${cocktail.strDrinkThumb}/preview",
                            textName = cocktail.strDrink,
                            textCategory = "${cocktail.strCategory}",
                            difficulty = cocktail.computeDifficulty(),
                            date = "${cocktail.dateModified}",
                            textIngredients = cocktail.getIngredients()
                                .joinToString(separator = "\n") { "· $it" }
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                    }
                }
            }
        }
    } else {
        // Display empty state
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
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
            Spacer(modifier = Modifier.size(90.dp)) // Space of Navbar
        }
    }
}