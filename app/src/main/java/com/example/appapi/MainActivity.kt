package com.example.appapi


import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.appapi.data.repository.FakeRepository
import com.example.appapi.ui.components.screens.FavoritesScreen
import com.example.appapi.ui.components.screens.HomeScreen
import com.example.appapi.ui.components.screens.Recipe
import com.example.appapi.ui.components.screens.RecipeScreen
import com.example.appapi.ui.components.screens.Search
import com.example.appapi.ui.components.screens.ShowEcranFavoris
import com.example.appapi.ui.components.screens.ShowEcranProfil
import com.example.appapi.ui.components.screens.ShowRegisterScreen
import com.example.appapi.ui.theme.AppAPITheme

val accentColor = Color(240, 73, 106)

val routeHome = "home"
val routeSearch = "search"
val routeFavorites = "favorites"
val routeRecipe = "recipe"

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
        bottomBar = {BottomBar(contextForToast = contextForToast, navController = navController,viewModel)},
    ){
        NavHost(
            modifier = modifier,
            navController = navController,
            startDestination = startDestination
        ){
            composable(routeHome){
                viewModel.previousDestination = navController.previousBackStackEntry?.destination?.route
                Log.d("SAM", "App: ${viewModel.previousDestination}")
                viewModel.screen_infofav=false
                viewModel.screen_infosearch=false
                if(viewModel.screen_infohome) {
                    RecipeScreen(navController = navController, viewModel = viewModel, bddViewModel = bddViewModel)
                }else {
                    HomeScreen(navController, viewModel, bddViewModel)
                }
            }
            composable(routeSearch){
                viewModel.previousDestination = navController.previousBackStackEntry?.destination?.route
                viewModel.screen_infohome=false
                viewModel.screen_infofav=false
                if(viewModel.screen_infosearch) {
                    RecipeScreen(navController = navController, viewModel = viewModel, bddViewModel = bddViewModel)
                } else {
                    Search(navController, viewModel = viewModel, bddViewModel = bddViewModel)
                }
            }
            composable(routeFavorites){
                viewModel.previousDestination = navController.previousBackStackEntry?.destination?.route
                viewModel.screen_infohome=false
                viewModel.screen_infosearch=false
                if(bddViewModel.screencree_profil) {
                    ShowEcranProfil(rvm = bddViewModel)
                }else if(bddViewModel.screenconnexion) {
                    ShowRegisterScreen(rvm = bddViewModel)
                }else if(bddViewModel.screenfavoris) {
                    if(viewModel.screen_infofav){
                        RecipeScreen(navController = navController, viewModel = viewModel, bddViewModel = bddViewModel)
                    }
                    else {
                        FavoritesScreen(navController,viewModel,bddViewModel)
                    }
                }
            }
            composable("${routeRecipe}/{idDrink}", arguments = listOf(navArgument("idDrink") { type = NavType.StringType })) {
                val idDrink = it.arguments?.getString("idDrink")
                Log.d("SAM", "IDDrink: ${idDrink}")
                if (idDrink != "-1") {
                    viewModel.updateSelectedCocktailById("$idDrink")
                }
                RecipeScreen(navController = navController, viewModel = viewModel, bddViewModel = bddViewModel)
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun HomePreview(){
    val contextForToast = LocalContext.current.applicationContext
    val navController = rememberNavController()
    val fakeBddViewModel = BddViewModel(FakeRepository())
    fakeBddViewModel.cocktailUser.name = ""
    fakeBddViewModel.connecte = false
    val viewModel = CocktailsViewModel()
    val startDestination = "home"
    Scaffold (
        bottomBar = {BottomBar(contextForToast = contextForToast, navController = navController,viewModel)},
    ){
        NavHost(
            modifier = Modifier,
            navController = navController,
            startDestination = startDestination
        ){
            composable("home"){
                HomeScreen(navController,viewModel,fakeBddViewModel)
            }
        }
    }
}


@Composable
fun BottomBar(contextForToast: Context, navController: NavHostController,viewModel: CocktailsViewModel) {
    // Default item selected
    viewModel.selectedNavItem = 0

    viewModel.verifconnexion=false
    viewModel.isSearchActive=false

    // List of items in the bar
    val navigationItems = listOf(
        NavigationItem.Home,
        NavigationItem.Search,
        NavigationItem.Favorites
    )

    NavigationBar (
        containerColor = Color.White,
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp, 18.dp, 0.dp, 0.dp))
    ){
        navigationItems.forEachIndexed { index, item ->
            val icon = painterResource(id = item.iconRes)
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = icon,
                        contentDescription = null,
                        modifier = Modifier
                            .size(20.dp)
                            .background(Color.Transparent),
                    ) },
                label = {
                    Text(
                        text = item.label,
                        style = MaterialTheme.typography.bodyLarge,
                        ) },
                selected = viewModel.selectedNavItem == index,
                onClick = {
                    when (item) {
                        is NavigationItem.Home -> navController.navigate("home")
                        is NavigationItem.Search -> navController.navigate("search")
                        is NavigationItem.Favorites -> navController.navigate("favorites")
                        else -> {
                            // les autres cas sont pour la topbar ou le menu glissant
                        }
                    }
                    viewModel.selectedNavItem = index
                },
                colors = androidx.compose.material3.NavigationBarItemDefaults
                    .colors(
                        selectedIconColor = accentColor,
                        selectedTextColor = accentColor,
                        indicatorColor = Color.White,
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray
                    ),

            )
        }
    }
}

/**
 * Call this method to go to the previous destination
 * Use previous destination and update the selected icon into the navbar
 */
fun previousDestination(navController : NavHostController, viewModel : CocktailsViewModel){
    navController.navigate(viewModel.previousDestination!!)
    when(viewModel.previousDestination!!){
        routeSearch ->  viewModel.selectedNavItem = 1
        routeFavorites -> viewModel.selectedNavItem = 2
        else -> viewModel.selectedNavItem = 0
    }
}