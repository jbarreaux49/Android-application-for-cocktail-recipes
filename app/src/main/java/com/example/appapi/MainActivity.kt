package com.example.appapi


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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appapi.ui.theme.AppAPITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppAPITheme {
                // Create a ViewModel instance
                val viewModel: CocktailsViewModel by viewModels()

                // Observe the state in the ViewModel
                val cocktailsState = viewModel.cocktails

                // Display a list of cocktails in a LazyColumn
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LazyColumn {
                        items(cocktailsState.value.drinks) { cocktail ->
                            Text(text="id: ${cocktail.idDrink}")
                            Text(text="name: ${cocktail.strDrink}")
                        }
                    }
                    containerHome()
                }
            }
        }
    }
}

@Preview(showBackground = true, heightDp = 600)
@Composable
fun containerHome(){
    val space = 10.dp
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .background(Color.Yellow) // Juste pour visualiser la colonne
        ) {
            accountName()
            searchBar()
            Spacer(modifier = Modifier.size(space))
            categories()
            Spacer(modifier = Modifier.size(space))
            highlightedCocktail()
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
                color=Color(240, 73, 106),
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
            colors = ButtonDefaults.buttonColors(containerColor = Color(240, 73, 106)),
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
                colors = ButtonDefaults.buttonColors(containerColor = Color(226,75,68)),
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

@Preview(showBackground = true)
@Composable
fun highlightedCocktail() {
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
        bigCard()
    }
}

@Preview(showBackground = true)
@Composable
fun bigCard(){
    Column {
        Icon(
            painter = painterResource(id = R.drawable.search),
            modifier = Modifier.size(1000.dp),
            contentDescription = null,
            tint = Color.Cyan
        )//Remplacer par une image random
        Box{
            //Todo Faire le texte et pouvoir chercher une image auto
        }

    }

}

@Composable
fun notif(search: String){
    Column(){
        Text(text = "search : $search")
    }
}