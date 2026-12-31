package com.example.skypulse.Weather.WeatherScreen.weatherFunction

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.skypulse.Weather.data.model.DailyWeather
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import com.example.skypulse.Weather.WeatherScreen.WeatherUIcomp.HourlyWeatherIcon
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private fun formatDayDate(date: String): String {
    val parsedDate = LocalDate.parse(date)

    return parsedDate.format(
        DateTimeFormatter.ofPattern(
            "EEE, d MMM",
            Locale.getDefault()
        )
    )
}

@Composable
fun DailyForecastSection(
    dailyWeather: List<DailyWeather>,
    onDaySelected: (DailyWeather) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(10.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = "7-Day Forecast",
            style = MaterialTheme.typography.titleMedium
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth()
        ) {
            items(dailyWeather){day ->
                Column(
                    modifier = Modifier
                        .padding(6.dp)
                        .width(100.dp)
                        .clickable {
                            onDaySelected(day)
                        }
                        .background(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                   // Text(text = day.date)
                    Text(text = formatDayDate(day.date))
                    HourlyWeatherIcon(
                        weatherCode = day.weatherCode,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "${day.maxTemperature.toInt()}°",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Text(
                        text = "${day.minTemperature.toInt()}°",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "${day.precipitationProbability}% rain",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}