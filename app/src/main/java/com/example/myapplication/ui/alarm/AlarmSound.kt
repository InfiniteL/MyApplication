package com.example.myapplication.ui.alarm

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun AlarmSoundDialog(onDismiss: () -> Unit, onConfirm: (String) -> Unit) {
    var selectedSound by remember { mutableStateOf("기상 나팔") }
    val sounds = listOf("캐주얼 게임", "기상 나팔", "맑은 벨소리", "민방위 훈련", "닭소리", "시끄러운 닭들", "타라타타", "인더스트리얼 비트")

    Card(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
                Text("알림음", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                IconButton(onClick = { onConfirm(selectedSound) }) {
                   Icon(Icons.Default.Check, contentDescription = "Confirm")
                }
            }
            
            // Random Play Mock
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(80.dp),
                onClick = { /* Random Play Logic */ }
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "내가 가진 노래 중에서\n랜덤 재생", 
                        style = MaterialTheme.typography.titleMedium, 
                        fontWeight = FontWeight.Bold, 
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }

            // Sound List
            LazyColumn {
                items(sounds) { sound ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedSound = sound }
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(checked = selectedSound == sound, onCheckedChange = { selectedSound = sound })
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(sound)
                        }
                        IconButton(onClick = { /* Preview Sound */ }) {
                             Icon(Icons.Default.PlayArrow, contentDescription = "Play")
                        }
                    }
                    Divider(color = Color.LightGray.copy(alpha=0.2f))
                }
            }
        }
    }
}
