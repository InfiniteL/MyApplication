package com.example.myapplication.ui.clock

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

data class CityClock(val city: String, val timeZone: String)

@Composable
fun WorldClockScreen() {
    val cities = listOf(
        CityClock("서울", "Asia/Seoul"),
        CityClock("뉴욕", "America/New_York"),
        CityClock("런던", "Europe/London"),
        CityClock("파리", "Europe/Paris"),
        CityClock("도쿄", "Asia/Tokyo"),
        CityClock("시드니", "Australia/Sydney")
    )
    
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("세계 시각", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        
        LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items(cities) { cityClock ->
                CityClockItem(cityClock)
            }
        }
    }
}

@Composable
fun CityClockItem(cityClock: CityClock) {
    val calendar = Calendar.getInstance(TimeZone.getTimeZone(cityClock.timeZone))
    val timeFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
    timeFormat.timeZone = TimeZone.getTimeZone(cityClock.timeZone)
    val time = timeFormat.format(Date())
    
    val dateFormat = SimpleDateFormat("MM월 dd일 EEEE", Locale.KOREAN)
    dateFormat.timeZone = TimeZone.getTimeZone(cityClock.timeZone)
    val date = dateFormat.format(Date())

    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(cityClock.city, style = MaterialTheme.typography.titleLarge)
                Text(date, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
            }
            Text(time, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }
    }
}
