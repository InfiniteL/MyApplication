package com.example.myapplication.ui.timer

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.TimerBlue
import kotlinx.coroutines.delay
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun TimerScreen() {
    var totalTimeSeconds by remember { mutableStateOf(0L) }
    var remainingTimeSeconds by remember { mutableStateOf(0L) }
    var isRunning by remember { mutableStateOf(false) }

    LaunchedEffect(isRunning, remainingTimeSeconds) {
        if (isRunning && remainingTimeSeconds > 0) {
            delay(1000L)
            remainingTimeSeconds--
        } else if (remainingTimeSeconds == 0L) {
            isRunning = false
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        
        // Circular Timer Visualization
        Box(contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.size(300.dp)) {
                drawArc(
                    color = Color.LightGray.copy(alpha = 0.3f),
                    startAngle = 0f,
                    sweepAngle = 360f,
                    useCenter = false,
                    style = Stroke(width = 20.dp.toPx())
                )
                val progress = if (totalTimeSeconds > 0) remainingTimeSeconds.toFloat() / totalTimeSeconds else 0f
                drawArc(
                    color = TimerBlue,
                    startAngle = -90f,
                    sweepAngle = 360f * progress,
                    useCenter = false,
                    style = Stroke(width = 20.dp.toPx())
                )
            }
            
            Text(
                text = formatTime(remainingTimeSeconds),
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        // Numeric Keypad / Presets
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                PresetButton("1분") { setTimer(60, { totalTimeSeconds = it }, { remainingTimeSeconds = it }) }
                PresetButton("3분") { setTimer(180, { totalTimeSeconds = it }, { remainingTimeSeconds = it }) }
                PresetButton("5분") { setTimer(300, { totalTimeSeconds = it }, { remainingTimeSeconds = it }) }
                PresetButton("10분") { setTimer(600, { totalTimeSeconds = it }, { remainingTimeSeconds = it }) }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                PresetButton("30분") { setTimer(1800, { totalTimeSeconds = it }, { remainingTimeSeconds = it }) }
                PresetButton("60분") { setTimer(3600, { totalTimeSeconds = it }, { remainingTimeSeconds = it }) }
                PresetButton("120분") { setTimer(7200, { totalTimeSeconds = it }, { remainingTimeSeconds = it }) }
                PresetButton("초기화") { 
                    isRunning = false
                    totalTimeSeconds = 0
                    remainingTimeSeconds = 0
                }
            }
        }

        // Controls
        Row(
            modifier = Modifier.padding(bottom = 32.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
             Button(
                 onClick = { isRunning = !isRunning },
                 colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
             ) {
                 Text(if (isRunning) "일시정지" else "시작")
             }
        }
    }
}

@Composable
fun PresetButton(label: String, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(70.dp)
            .background(Color.LightGray.copy(alpha = 0.3f), CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text = label, fontWeight = FontWeight.SemiBold)
    }
}

fun setTimer(seconds: Long, setTotal: (Long) -> Unit, setRemaining: (Long) -> Unit) {
    setTotal(seconds)
    setRemaining(seconds)
}

fun formatTime(seconds: Long): String {
    val h = seconds / 3600
    val m = (seconds % 3600) / 60
    val s = seconds % 60
    return String.format("%02d : %02d : %02d", h, m, s)
}
