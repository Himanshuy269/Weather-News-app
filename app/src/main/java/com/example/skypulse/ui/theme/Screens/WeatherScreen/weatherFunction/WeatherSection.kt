package com.example.skypulse.ui.theme.Screens.WeatherScreen.weatherFunction

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.skypulse.data.model.WeatherData
import com.example.skypulse.ui.theme.Screens.WeatherScreen.WeatherUIcomp.WeatherInfoCard
import com.example.skypulse.ui.theme.Screens.WeatherScreen.WeatherUIcomp.getWeatherBackground

@Composable
fun WeatherSection(weather: WeatherData) {
    // var temperature by remember { mutableStateOf(28) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = getWeatherBackground(weather.condition),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(12.dp)
    ) {
        WeatherHeader(weather = weather)
        Spacer(modifier = Modifier.height(8.dp))
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                WeatherInfoCard(
                    title = "Feels Like",
                    value = "${weather.feelsLike}°C",
                    icon = Icons.Default.Thermostat,
                    modifier = Modifier.weight(1f)
                )
                WeatherInfoCard(
                    title = "Condition",
                    value = weather.condition,
                    icon = Icons.Default.Cloud,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                WeatherInfoCard(
                    title = "Humidity",
                    value = "${weather.humidity}%",
                    icon = Icons.Default.WaterDrop,
                    modifier = Modifier.weight(1f)
                )
                WeatherInfoCard(
                    title = "Wind",
                    value = "${weather.windSpeed} km/h",
                    icon = Icons.Default.Air,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}