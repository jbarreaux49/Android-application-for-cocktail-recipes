package com.example.appapi


import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.appapi.ui.theme.AppAPITheme

val accentColor = Color(240, 73, 106)

class MainActivity : ComponentActivity() {

    val bddViewModel: BddViewModel by viewModels {
        BddViewModel.BddViewModelFactory((application as CocktailsApplication).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppAPITheme {
                val viewModel: CocktailsViewModel by viewModels()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    App(shouldExitApp = true, viewModel = viewModel, bddViewModel = bddViewModel)
                }
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(
    modifier: Modifier = Modifier,
    startDestination: String = "home",
    shouldExitApp: Boolean,
    viewModel: CocktailsViewModel,
    navController: NavHostController = rememberNavController(),
    bddViewModel: BddViewModel
){
    // on a besoin d'un contexte pour afficher des toasts
    val contextForToast = LocalContext.current.applicationContext

    Scaffold (
        bottomBar = {BottomBar(contextForToast = contextForToast, navController = navController)},
    ){
        NavHost(
            modifier = modifier,
            navController = navController,
            startDestination = startDestination
        ){
            composable("home"){
                Home(navController,viewModel)
            }
            composable("search"){
                //TODO Mettre l'ecran
            }
            composable("favorites"){
                if(bddViewModel.screencree_profil) {
                    ShowEcranProfil(rvm = bddViewModel)
                }else if(bddViewModel.screenconnexion) {
                    ShowRegisterScreen(rvm = bddViewModel)
                }else if(bddViewModel.screenfavoris) {
                    ShowEcranFavoris(rvm = bddViewModel)
                }
            }
        }
    }
}

@Composable
fun BottomBar(contextForToast: Context, navController: NavHostController) {
    // Need context to display toast
    // Keep in mind the selected item
    var selectedItem by rememberSaveable { mutableStateOf(-1) }

    // List of items in the bar
    val navigationItems = listOf(
        NavigationItem.Home,
        NavigationItem.Search,
        NavigationItem.Favorites
    )


    NavigationBar (
        containerColor = Color.White,
        contentColor = Color.Red
    ){
        navigationItems.forEachIndexed { index, item ->
            val icon = painterResource(id = item.iconRes)
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = icon,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = Color.Gray
                    ) },
                label = {
                    Text(
                        item.label,
                        style = MaterialTheme.typography.bodyLarge
                        ) },
                selected = selectedItem == index,
                onClick = {
                    when (item) {
                        is NavigationItem.Home -> navController.navigate("home")
                        is NavigationItem.Search -> navController.navigate("search")
                        is NavigationItem.Favorites -> navController.navigate("favorites")
                        else -> {
                            // les autres cas sont pour la topbar ou le menu glissant
                        }
                    }
                    selectedItem = index
                }
            )
        }
    }
}

@Composable
fun Home(navController: NavHostController,viewModel: CocktailsViewModel){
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

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun accountName(){//If not connected, show application name
    Column {
        Text(
            text = "sipology",
            style = TextStyle(
                color=accentColor,
                fontFamily = FontFamily(Font(R.font.sfpro)),
                fontWeight = FontWeight.ExtraBold,
                fontSize = 25.sp
            )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun searchBar() {
    var search by rememberSaveable { mutableStateOf("") }

    Row (
        modifier = Modifier
            .border(
                BorderStroke(1.dp, Color(231, 231, 231)),
                shape = RoundedCornerShape(8.dp)
            )
            .height(54.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        BasicTextField(
            value = search,
            onValueChange = { search = it },
            textStyle = TextStyle(color = Color.Black),
            decorationBox = { innerTextField ->
                Row {
                    Row(modifier = Modifier.padding(15.dp)) {
                        if (search.isEmpty()) {

                            Icon(
                                painter = painterResource(id = R.drawable.search),
                                modifier = Modifier.size(20.dp),
                                contentDescription = null,
                                tint = Color.Gray
                            )
                            Spacer(modifier = Modifier.size(4.dp))
                            Text("Search", color = Color.Gray)

                        } else {
                            innerTextField()
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(0.65f)
        )
        Button(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(5.dp),
            onClick = {
                Log.d("TAG", "bouton ecran 1")
            },
            shape = RoundedCornerShape(5.dp),
            colors = ButtonDefaults.buttonColors(containerColor = accentColor),
            contentPadding = PaddingValues(0.dp)
        ) {
            Row (verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()){
                Text(text = "Filters",
                    fontSize = 15.sp,
                    style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.size(4.dp))
                Icon(painter = painterResource(id = R.drawable.chevron_bottom),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp))
            }
        }
    }
    notif(search)//Voir que ça fonctionne

}


@Preview(showBackground = true)
@Composable
fun categories(){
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
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(102,190,85)),
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = "Coffee/Tea",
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
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Text(
                    text = "Shot",
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = fontSize
                )
            }
        }
    }
}


@Composable
fun highlightedCocktail(viewModel: CocktailsViewModel) {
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
        bigCard(viewModel = viewModel)
    }
}


/*
LazyColumn {
    items(cocktailsState.value.drinks) { cocktail ->
        Text(text="id: ${cocktail.idDrink}")
        Log.d("JB", "oui")
        viewModel.CocktailItem(cocktail =cocktail.strDrinkThumb)
    }
}
 */


@Composable
fun bigCard(viewModel: CocktailsViewModel){
    val configuration = LocalConfiguration.current
    val screenWidth: Dp = configuration.screenWidthDp.dp

    Column(
        modifier = Modifier
            .border(
                BorderStroke(1.dp, Color(231, 231, 231)),
                shape = RoundedCornerShape(18.dp)
            )
            .fillMaxWidth()
            .shadow(5.dp, RoundedCornerShape(18.dp))
            .background(Color.White, RoundedCornerShape(18.dp))
    ) {
        val cocktailsState = viewModel._random
        val firstCocktail = cocktailsState.value.drinks.firstOrNull()
        if (firstCocktail != null) {
            viewModel.CocktailItem(firstCocktail.strDrinkThumb, screenWidth)
        }
        Column(
            modifier = Modifier.padding(
                horizontal = 40.dp,
                vertical = 10.dp
            )
        ) {
            Text(
                text = "Christmas Mojito",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.bodyLarge)
            Text(
                text = "Cocktail glass",
                style = MaterialTheme.typography.bodyLarge)
            Row (
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ){
                stars(29.dp, 2, accentColor)
                Text(
                    text = "15-10-2022",
                    color = Color.Gray
                )
            }
        }

    }
}

@Composable
fun stars(size : Dp, coloring : Int, color: Color){
    Row{
        repeat(coloring){
            Icon(painter = painterResource(id = R.drawable.star) ,
                contentDescription = null,
                modifier = Modifier.size(size),
                tint = color)
        }
        repeat((5-coloring)){
            Icon(painter = painterResource(id = R.drawable.star) ,
                contentDescription = null,
                modifier = Modifier.size(size))
        }
    }
}

@Composable
fun notif(search: String){
    Column(){
        Text(text = "search : $search")
    }
}

@Composable
fun AppPreview(
    viewModel: CocktailsViewModel,
    bddViewModel: BddViewModel
) {
    AppAPITheme {
        App(Modifier, "home", false, viewModel = viewModel,bddViewModel=bddViewModel)
    }
}
