package com.example.skypulse.ui.theme.Screens.WeatherScreen.weatherFunction

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.skypulse.data.model.HourlyWeather
import com.example.skypulse.data.model.getWeatherConditionFromCode
import com.example.skypulse.ui.theme.Screens.WeatherScreen.WeatherUIcomp.HourlyWeatherIcon
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private fun formatHour(time: String): String {
    val dateTime = LocalDateTime.parse(time)

    return dateTime.format(
        DateTimeFormatter.ofPattern("h a", Locale.getDefault())
    )
}
@Composable
fun HourlyForecastSection(
    hourlyWeather: List<HourlyWeather>,
    modifier: Modifier = Modifier
) {
    val currentHour = LocalDateTime.now()
        .withMinute(0)
        .withSecond(0)
        .withNano(0)
//    val next24Hours = hourlyWeather
//        .filter { hour ->
//            !LocalDateTime.parse(hour.time).isBefore(currentHour)
//        }.take(24)
    Column(
        modifier = Modifier
            .padding(10.dp)
            .fillMaxWidth()
    ){
        Text(
            text = "Next 24 Hours",
            style = MaterialTheme.typography.titleMedium
        )
        LazyRow(
            modifier = Modifier.fillMaxWidth()
        ) {
            items(hourlyWeather){hour ->
                val isCurrentHour =
                    LocalDateTime.parse(hour.time).isEqual(currentHour)
                Column(
                    modifier = Modifier
                        .padding(8.dp)
                        .width(100.dp)
                        .background(
                            color = if (isCurrentHour)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surfaceVariant,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(12.dp),

                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        //text = if (isCurrentHour) "NOW" else formatHour(hour.time),
                        text = if (isCurrentHour) {
                            "NOW"
                        } else {
                            "${formatForecastDate(hour.time)}\n${formatHour(hour.time)}"
                        },
                        style = MaterialTheme.typography.labelMedium)
                    HourlyWeatherIcon(
                        weatherCode = hour.weatherCode,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        //text = "${hour.temperature}°",
                        text = "${"%.1f".format(hour.temperature)}°",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = getWeatherConditionFromCode(hour.weatherCode),
                        style = MaterialTheme.typography.labelMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        //text = "${hour.precipitationProbability}% Rain",
                                text = "${hour.precipitationProbability}% rain",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

private fun formatForecastDate(time: String): String {
    val date = LocalDateTime.parse(time).toLocalDate()
    val today = LocalDateTime.now().toLocalDate()
    val tomorrow = today.plusDays(1)

    return when (date) {
        today -> "Today"
        tomorrow -> "Tomorrow"
        else -> date.format(
            DateTimeFormatter.ofPattern("EEE, d MMM", Locale.getDefault())
        )
    }
}