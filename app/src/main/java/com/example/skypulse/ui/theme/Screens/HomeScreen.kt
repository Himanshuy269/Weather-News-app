package com.example.skypulse.ui.theme.Screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.skypulse.data.model.CitySearchUiState
import com.example.skypulse.data.model.WeatherUiState
import com.example.skypulse.ui.theme.Screens.NewsScreen.NewsFunction.NewsSection
import com.example.skypulse.ui.theme.Screens.WeatherScreen.weatherFunction.CitySearchBar
import com.example.skypulse.ui.theme.Screens.WeatherScreen.weatherFunction.WeatherSection
import com.example.skypulse.ui.theme.viewModel.WeatherViewModel
import com.google.android.gms.location.LocationServices
import java.util.jar.Manifest
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
//import android.Manifest
import android.Manifest.permission
import android.widget.Toast
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.collectAsState
import com.example.skypulse.ui.theme.Screens.WeatherScreen.weatherFunction.DailyForecastSection
import com.example.skypulse.ui.theme.Screens.WeatherScreen.weatherFunction.HourlyForecastSection

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    val viewModel: WeatherViewModel = viewModel()
    val weatherState by viewModel.weatherState.collectAsStateWithLifecycle() //obvserve stateFlow
    val selectedDate by viewModel.selectedDate.collectAsStateWithLifecycle()

    val selectedDayHourlyWeather by
    viewModel.selectedDayHourlyWeather.collectAsStateWithLifecycle()
    val citySearchState by viewModel.citySearchState.collectAsStateWithLifecycle()
    var searchQuery by remember {
        mutableStateOf("")
    }

    val context = LocalContext.current
    val fusedLocationClient = //retrieve location
        remember { LocationServices.getFusedLocationProviderClient(context) }

    val locationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestMultiplePermissions()
        ) { permissions ->

            val fineLocationGranted =
                permissions[android.Manifest.permission.ACCESS_FINE_LOCATION] == true

            val coarseLocationGranted =
                permissions[android.Manifest.permission.ACCESS_COARSE_LOCATION] == true
            val hasFineLocation =
                ContextCompat.checkSelfPermission(
                    context,
                    android.Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED

            val hasCoarseLocation =
                ContextCompat.checkSelfPermission(
                    context,
                    android.Manifest.permission.ACCESS_COARSE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED

            if (hasFineLocation || hasCoarseLocation) {
                fusedLocationClient.lastLocation
                    .addOnSuccessListener { location ->

                        if (location != null) {
                            viewModel.getWeatherForLocation(
                                latitude = location.latitude,
                                longitude = location.longitude
                            )
                        } else {
                            Toast.makeText(
                                context,
                                "unable to get location. Try again. ",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
            }
        }

    LazyColumn {
        item {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "SkyPulse",
                        fontSize = 28.sp
                    )
                    IconButton(
                        onClick = { viewModel.updateWeather() }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh Weather"
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CitySearchBar(
                        query = searchQuery,
                        onQueryChange = {
                            searchQuery = it
                        },
                        onSearch = {
                            viewModel.CitySearch(searchQuery)
                        },
                        modifier = Modifier.weight(1f)
                    )

                    IconButton(
                        onClick = {
                            locationPermissionLauncher.launch(
                                arrayOf(
                                    android.Manifest.permission.ACCESS_FINE_LOCATION,
                                    android.Manifest.permission.ACCESS_COARSE_LOCATION
                                )
                            )
                        },
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Current location"
                        )
                    }
                }


                when (val state = citySearchState) {

                    CitySearchUiState.Idle -> {
                        // Nothing to display
                    }

                    CitySearchUiState.Loading -> {
                        CircularProgressIndicator()
                    }

                    is CitySearchUiState.Success -> {
                        Column {
                            if (state.cities.isEmpty()) {
                                Text(
                                    text = "No cities found",
                                    color = MaterialTheme.colorScheme.error
                                )
                            } else {
                                state.cities.forEach { city ->
                                    Text(
                                        text = "${city.name}, ${city.country}",
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                //searchQuery = city.name
                                                viewModel.selectCity(city)
                                            }
                                            .padding(12.dp)

                                    )
                                }
                            }
                        }
                    }

                    is CitySearchUiState.Error -> {
                        Text(
                            text = state.message,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Weather Section
                when (val state = weatherState) {
                    is WeatherUiState.Error -> Text("Error: ${state.message}")
                    WeatherUiState.Loading -> Text("Loading weather")
                    is WeatherUiState.Success -> {
                        Column {
                            if (state.isRefreshing) {
                                CircularProgressIndicator()
                            }
                            WeatherSection(state.weather)
                            Spacer(modifier = Modifier.height(20.dp))
                            HorizontalDivider(thickness = 2.dp,
                                color = MaterialTheme.colorScheme.outline)
                            HourlyForecastSection(
//                                hourlyWeather = state.hourlyWeather
                                  hourlyWeather = selectedDayHourlyWeather
                            )
                            Spacer(modifier = Modifier.height(24.dp))
                            HorizontalDivider(thickness = 2.dp,
                                color = MaterialTheme.colorScheme.outline)
                            DailyForecastSection(state.dailyWeather,
                                onDaySelected = { day ->
                                    viewModel.selectDay(day)
                                })

                            state.refreshError?.let { error ->
                                Text(
                                    text = error,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }

            }
        }
    }
}