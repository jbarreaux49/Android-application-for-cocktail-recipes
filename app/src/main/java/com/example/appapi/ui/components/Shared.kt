package com.example.appapi.ui.components

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appapi.BddViewModel
import com.example.appapi.R
import com.example.appapi.accentColor
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.remember
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.IconButton
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.SoftwareKeyboardController
import androidx.compose.ui.tooling.preview.Preview
import com.example.appapi.CocktailsViewModel

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun searchBar(cocktailsViewModel: CocktailsViewModel) {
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
            value = cocktailsViewModel.text.value,
            onValueChange = {
                if (it.length <= 25) {
                    cocktailsViewModel.text.value=it
                }
            },
            textStyle = TextStyle(color = Color.Black),
            decorationBox = { innerTextField ->
                Row {
                    Row(modifier = Modifier.padding(15.dp)) {
                        if (cocktailsViewModel.text.value.isEmpty()) {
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
                cocktailsViewModel.splitStringByColon(cocktailsViewModel.text.value)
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
    notif(cocktailsViewModel.text.value)
}

@Preview(showBackground = true)
@Composable
fun SearchPreview(){
    val fakeviewmodel = CocktailsViewModel()
    searchBar(cocktailsViewModel = fakeviewmodel)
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
