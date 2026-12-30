package com.example.skypulse.ui.theme.Screens.WeatherScreen.weatherFunction


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.skypulse.data.model.WeatherData
import com.example.skypulse.ui.theme.Screens.WeatherScreen.WeatherUIcomp.WeatherIcon
import com.example.skypulse.ui.theme.Screens.WeatherScreen.WeatherUIcomp.getWeatherTextColor

@Composable
fun WeatherHeader(weather: WeatherData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = weather.cityName,
            fontSize = 22.sp,
            color = getWeatherTextColor(weather.condition)
        )
        Spacer(modifier = Modifier.height(8.dp))
        WeatherIcon(
            condition = weather.condition,
            modifier = Modifier.size(36.dp)
        )
        Text(
            text = "${weather.temperature}°C",
            fontSize = 36.sp,
            color = getWeatherTextColor(weather.condition)
        )

        //Spacer(modifier = Modifier.height(8.dp))
    }
}
