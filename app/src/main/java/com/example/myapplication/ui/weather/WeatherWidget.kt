package com.example.myapplication.ui.weather

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.weather.CurrentWeather
import com.example.myapplication.data.weather.RetrofitClient
import com.example.myapplication.data.weather.getWeatherDescription
import kotlinx.coroutines.launch

@Composable
fun WeatherWidget() {
    val scope = rememberCoroutineScope()
    var weather by remember { mutableStateOf<CurrentWeather?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    fun fetchWeather() {
        scope.launch {
            isLoading = true
            errorMessage = null
            try {
                // Default location: Seoul
                val response = RetrofitClient.weatherApi.getCurrentWeather(37.5665, 126.9780)
                weather = response.currentWeather
            } catch (e: Exception) {
                errorMessage = "실패"
            } finally {
                isLoading = false
            }
        }
    }

    LaunchedEffect(Unit) {
        fetchWeather()
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "서울 날씨",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                } else if (errorMessage != null) {
                    Text(errorMessage!!, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                } else if (weather != null) {
                    Text(
                        text = "${weather!!.temperature}°C | ${getWeatherDescription(weather!!.weatherCode)}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                } else {
                    Text("데이터 없음")
                }
            }
            
            IconButton(onClick = { fetchWeather() }) {
                Icon(Icons.Default.Refresh, contentDescription = "Refresh Weather")
            }
        }
    }
}
