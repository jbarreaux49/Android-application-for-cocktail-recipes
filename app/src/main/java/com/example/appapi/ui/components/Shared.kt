package com.example.appapi.ui.components

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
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
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.appapi.BddViewModel
import com.example.appapi.CocktailsViewModel
import com.example.appapi.R
import com.example.appapi.accentColor
import java.util.Date
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.remember
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.foundation.clickable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction


@OptIn(ExperimentalComposeUiApi::class)
@Preview(showBackground = true)
@Composable
fun searchBar() {
    var search by rememberSaveable { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    var selectedFilter by remember { mutableStateOf("Filter") }
    val contextForToast = LocalContext.current.applicationContext
    val keyboard = LocalSoftwareKeyboardController.current

    val keyboardController = LocalSoftwareKeyboardController.current

    Row(
        modifier = Modifier
            .border(
                BorderStroke(1.dp, Color(231, 231, 231)),
                shape = RoundedCornerShape(8.dp)
            )
            .height(54.dp)
            .clickable {
                keyboardController?.hide()
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        BasicTextField(
            maxLines = 1,
            value = search,
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    keyboardController?.hide()
                }
            ),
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

        Box(
            modifier=Modifier.padding(5.dp)
        ) {
            Button(
                onClick = {
                    expanded = !expanded
                },
                shape = RoundedCornerShape(5.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = selectedFilter,
                        fontSize = 15.sp,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.size(4.dp))
                    Icon(
                        painter = painterResource(id = R.drawable.chevron_bottom),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            if (expanded) {
                DropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false } ,
                    modifier = Modifier.fillMaxWidth(0.35f)
                ) {
                    DropdownMenuItem(
                        text = { Text("FirstLetter") },
                        onClick = { Toast.makeText(contextForToast, "FirstLetter", Toast.LENGTH_SHORT).show()
                            expanded = false
                            search="FirstLetter:"}
                    )
                    DropdownMenuItem(
                        text = { Text("By Glass") },
                        onClick = { Toast.makeText(contextForToast, "By Glass", Toast.LENGTH_SHORT).show()
                            expanded = false
                            search="ByGlass:"}
                    )
                }
            }
        }
    }
    notif(search)
}



@Composable
fun notif(search: String){
    Column(){
        Text(text = "search : $search")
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
fun accountName(rvm: BddViewModel?){//If not connected, show application name
    Column {
        if (rvm != null) {
            Text(
                text = rvm.cocktailUser.name,
                style = TextStyle(
                    color= accentColor,
                    fontFamily = FontFamily(Font(R.font.sfpro)),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 25.sp
                )
            )
        }
        else {
            Text(
                text = "sipology",
                style = TextStyle(
                    color= accentColor,
                    fontFamily = FontFamily(Font(R.font.sfpro)),
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 25.sp
                )
            )
        }
    }
}
