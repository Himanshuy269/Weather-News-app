package com.example.skypulse.Weather.viewModel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.skypulse.Weather.data.model.WeatherData
import com.example.skypulse.Weather.data.model.WeatherUiState
import com.example.skypulse.Weather.data.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.viewModelScope
import com.example.skypulse.Weather.data.model.CityData
import com.example.skypulse.Weather.data.model.CitySearchUiState
import com.example.skypulse.Weather.data.model.DailyWeather
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalDateTime
import kotlin.collections.emptyList


class WeatherViewModel : ViewModel(){
    private val _weatherState = MutableStateFlow<WeatherUiState>(
        WeatherUiState.Loading
    )
    val weatherState: StateFlow<WeatherUiState> = _weatherState.asStateFlow()

    private val _citySearchState =
        MutableStateFlow<CitySearchUiState>(CitySearchUiState.Idle)

    val citySearchState: StateFlow<CitySearchUiState> =
        _citySearchState.asStateFlow()

    private val _selectedDate = MutableStateFlow(
        LocalDate.now().toString()
    )
    val selectedDate = _selectedDate.asStateFlow()
    fun selectDay(day: DailyWeather) {
        _selectedDate.value = day.date
    }

    val selectedDayHourlyWeather = combine(
        _weatherState,
        _selectedDate
    ){ state,selectedDate ->
        if(state is WeatherUiState.Success) {
            val now = LocalDateTime.now()
            state.hourlyWeather.filter { hour ->
                val hourDateTime = LocalDateTime.parse(hour.time) //take date of hour
                val isSelectedDate = hourDateTime.toLocalDate().toString() == selectedDate
                val isToday = selectedDate == now.toLocalDate().toString()
                isSelectedDate && ( !isToday || (!hourDateTime.isBefore(
                    now.withMinute(0).withSecond(0).withNano(0)
                )))
            }
        }else {
                emptyList()
            }
            }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    private val repository = WeatherRepository()
    init {
        loadWeather()
//        CitySearch()
    }

    fun selectCity(city: CityData) {
        _citySearchState.value = CitySearchUiState.Idle
        loadWeather(
            latitude = city.latitude,
            longitude = city.longitude,
            cityName = city.name
        )
    }

    fun getWeatherForLocation(
        latitude: Double,
        longitude: Double
    ) {
        loadWeather(
            latitude = latitude,
            longitude = longitude,
            cityName = "Current location"
        )
    }

   private fun loadWeather(
       latitude: Double = 28.6692,
       longitude: Double = 77.4538,
       cityName: String = "Ghaziabad"
   ){
       //_weatherState.value = WeatherUiState.Loading
       // Preserve previously loaded weather
       val previousWeather = when (val state = _weatherState.value) {
           is WeatherUiState.Success -> state.weather
           else -> null
       }
       val previousHourlyWeather = when (val state = _weatherState.value) {
           is WeatherUiState.Success -> state.hourlyWeather
           else -> emptyList()
       }

       val previousDailyWeather = when(val state = _weatherState.value){
           is WeatherUiState.Success -> state.dailyWeather
           else -> emptyList()
       }


       // Only show full-screen loading on initial load
       if (previousWeather == null) {
           _weatherState.value = WeatherUiState.Loading
       } else {
           _weatherState.value = WeatherUiState.Success(
               weather = previousWeather,
               hourlyWeather = previousHourlyWeather,
               dailyWeather = previousDailyWeather,
               isRefreshing = true
           )
           Log.d("WeatherDebug", "Refreshing: ${(_weatherState.value as? WeatherUiState.Success)?.isRefreshing}")
       }
       viewModelScope.launch {
           try {
               val response = repository.getWeather(
                   latitude = latitude,
                   longitude = longitude
               )
               val current = response.current

               val weather = WeatherData(
                  temperature = current.temperature,
                   cityName = cityName,
                   humidity = current.humidity,
                   windSpeed = current.windSpeed,
                   condition = getWeatherCondition(current.weatherCode),
                   feelsLike = current.feelsLike
               )
               val hourlyWeather = repository.getHourlyWeather(response)
               val dailyWeather = repository.getDailyWeather(response)
               Log.d("DailyForecast", "Total days: ${dailyWeather.size}")

               dailyWeather.forEach { day ->
                   Log.d(
                       "DailyForecast",
                       "${day.date} | Max: ${day.maxTemperature}° | Min: ${day.minTemperature}° | Rain: ${day.precipitationProbability}%"
                   )
               }
               _weatherState.value = WeatherUiState.Success(
                   weather=weather,
                   hourlyWeather = hourlyWeather,
                   dailyWeather = dailyWeather
               )
           } catch(e: Exception){

               if (previousWeather != null) {

                   // Keep old weather if refresh fails
                   _weatherState.value = WeatherUiState.Success(
                       weather = previousWeather,
                       hourlyWeather = previousHourlyWeather,
                       dailyWeather = previousDailyWeather,
                       refreshError = e.message ?: "Refresh failed"
                   )

               } else {

                   // Initial loading failed
                   _weatherState.value = WeatherUiState.Error(
                       e.message ?: "Something went wrong"
                   )
               }
           }
       }
    }
    private fun getWeatherCondition(code: Int): String {

        return when (code) {

            0 -> "Clear Sky"

            1 -> "Mainly Clear"

            2 -> "Partly Cloudy"

            3 -> "Overcast"

            45, 48 -> "Fog"

            in 51..57 -> "Drizzle"

            in 61..67 -> "Rain"

            in 71..77 -> "Snow"

            in 80..82 -> "Rain Showers"

            85, 86 -> "Snow Showers"

            in 95..99 -> "Thunderstorm"

            else -> "Unknown"
        }
    }
    fun updateWeather() {
        loadWeather()
    }

    fun CitySearch(cityName: String) {
        if(cityName.isBlank()){
            _citySearchState.value = CitySearchUiState.Idle
            return
        }
        else{
            _citySearchState.value = CitySearchUiState.Loading
            viewModelScope.launch {
             try{
                 val cities = repository.searchCity(cityName)
                 _citySearchState.value= CitySearchUiState.Success(cities)
             } catch(e : Exception){
                 _citySearchState.value =
                     CitySearchUiState.Error(
                         e.message ?: "City search failed"
                     )
             }
            }
        }
    }
}