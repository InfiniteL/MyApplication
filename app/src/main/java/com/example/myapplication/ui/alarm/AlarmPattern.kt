package com.example.myapplication.ui.alarm

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Calendar

@Composable
fun PatternSelectionDialog(onDismiss: () -> Unit, onConfirm: (String) -> Unit) {
    var selectedTab by remember { mutableStateOf(0) } // 0: Pattern, 1: Date
    var repeatCount by remember { mutableStateOf(1) }
    
    // Mock Weekdays
    val weekDays = listOf("일", "월", "화", "수", "목", "금", "토")
    var selectedDays by remember { mutableStateOf(setOf<String>()) }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(600.dp)
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.Close, contentDescription = "Close")
                }
                Text("패턴", fontWeight = FontWeight.Bold)
                TextButton(onClick = { onConfirm(if(selectedDays.isEmpty()) "한 번만" else selectedDays.joinToString(" ")) }) {
                    Text("완료")
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Tab Row (Visual only for now)
            Row(
                modifier = Modifier.fillMaxWidth().background(Color.LightGray.copy(alpha=0.2f), RoundedCornerShape(8.dp)),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TabButton("패턴", selectedTab == 0) { selectedTab = 0 }
                TabButton("날짜", selectedTab == 1) { selectedTab = 1 }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            if (selectedTab == 0) {
                 Text("반복 횟수", style = MaterialTheme.typography.labelLarge)
                 Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                     (1..5).forEach { count ->
                         FilterChip(
                             selected = repeatCount == count,
                             onClick = { repeatCount = count },
                             label = { Text("${count}회") }
                         )
                     }
                 }
                 
                 Spacer(modifier = Modifier.height(24.dp))
                 
                 Text("요일 반복", style = MaterialTheme.typography.labelLarge)
                 Row(
                     modifier = Modifier.fillMaxWidth(),
                     horizontalArrangement = Arrangement.SpaceBetween
                 ) {
                     weekDays.forEach { day ->
                         val isSelected = selectedDays.contains(day)
                         Box(
                             contentAlignment = Alignment.Center,
                             modifier = Modifier
                                 .size(40.dp)
                                 .clip(CircleShape)
                                 .background(if (isSelected) MaterialTheme.colorScheme.primary else Color.LightGray.copy(alpha=0.3f))
                                 .clickable {
                                     selectedDays = if (isSelected) selectedDays - day else selectedDays + day
                                 }
                         ) {
                             Text(
                                 text = day,
                                 color = if (isSelected) MaterialTheme.colorScheme.onPrimary else Color.Black
                             )
                         }
                     }
                 }
            } else {
                // Simple Calendar Grid Mock
                Text("2023년 7월", modifier = Modifier.align(Alignment.CenterHorizontally), fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(16.dp))
                LazyVerticalGrid(columns = GridCells.Fixed(7)) {
                    items(31) { day -> 
                        Box(
                            contentAlignment = Alignment.Center, 
                            modifier = Modifier.height(40.dp).clickable { }
                        ) {
                             Text("${day + 1}")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TabButton(text: String, isSelected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .padding(4.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(if (isSelected) MaterialTheme.colorScheme.surface else Color.Transparent)
            .clickable { onClick() }
            .padding(horizontal = 24.dp, vertical = 8.dp)
    ) {
        Text(text, fontWeight = if(isSelected) FontWeight.Bold else FontWeight.Normal)
    }
}
