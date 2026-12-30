package com.example.skypulse.ui.theme.Screens.WeatherScreen.weatherFunction

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier

@Composable
fun CitySearchBar(
    query: String,
    onQueryChange: (String) -> Unit, //Sends typed text to parent
    onSearch: () -> Unit, //Executes search when icon is clicked
    modifier: Modifier = Modifier
){
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        label = {
            Text("Search city")
        },
        placeholder = {
            Text("Enter city name")
        },
        trailingIcon = {
            IconButton(onClick = onSearch) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search"
                )
            }
        },
        singleLine = true,
        modifier = modifier
    )
}