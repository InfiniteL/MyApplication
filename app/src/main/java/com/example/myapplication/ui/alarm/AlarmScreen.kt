package com.example.myapplication.ui.alarm

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.myapplication.AndroidAlarmScheduler
import java.util.Locale

data class AlarmItem(
    val id: String,
    val hour: Int,
    val minute: Int,
    val days: String,
    val label: String,
    var isEnabled: Boolean = true,
    val memo: String? = null
)

@Composable
fun AlarmScreen() {
    // Mock Data
    val alarms = remember {
        mutableStateListOf(
            AlarmItem("1", 7, 0, "월, 화, 수, 목, 금", "기상"),
            AlarmItem("2", 8, 30, "주말", "운동"),
            AlarmItem("3", 23, 0, "매일", "취침")
        )
    }

    val context = LocalContext.current
    var showEditor by remember { mutableStateOf(false) }
    var editingAlarm by remember { mutableStateOf<AlarmItem?>(null) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                editingAlarm = null
                showEditor = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Add Alarm")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            Text(
                "알람",
                style = MaterialTheme.typography.displaySmall,
                modifier = Modifier.padding(16.dp),
                fontWeight = FontWeight.Bold
            )


            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(alarms) { alarm ->
                    AlarmCard(
                        alarm = alarm,
                        onToggle = { isEnabled ->
                            val index = alarms.indexOf(alarm)
                            if (index != -1) {
                                alarms[index] = alarm.copy(isEnabled = isEnabled)
                                // Trigger actual alarm scheduler
                                if (isEnabled) {
                                    AndroidAlarmScheduler(context).schedule(alarm.hour, alarm.minute, alarm.label)
                                } else {
                                    AndroidAlarmScheduler(context).cancel(alarm.label)
                                }
                            }
                        },
                        onClick = {
                            editingAlarm = alarm
                            showEditor = true
                        }
                    )
                }
            }
        }
    }

    if (showEditor) {
        AlarmEditor(
            alarmToEdit = editingAlarm,
            onDismiss = { showEditor = false },
            onSave = { savedAlarm ->
                if (editingAlarm != null) {
                    val index = alarms.indexOfFirst { it.id == savedAlarm.id }
                    if (index != -1) {
                        alarms[index] = savedAlarm
                    }
                } else {
                    alarms.add(savedAlarm)
                    Toast.makeText(context, "알람이 저장되었습니다.", Toast.LENGTH_SHORT).show()
                }
                showEditor = false
                AndroidAlarmScheduler(context).schedule(savedAlarm.hour, savedAlarm.minute, savedAlarm.label)
            }
        )
    }
}

@Composable
fun AlarmCard(alarm: AlarmItem, onToggle: (Boolean) -> Unit, onClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = String.format(Locale.getDefault(), "%02d:%02d", alarm.hour, alarm.minute),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (alarm.isEnabled) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.outline
                )
                Text(
                    text = "${alarm.label} | ${alarm.days}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (alarm.isEnabled) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.outline
                )
            }
            Switch(
                checked = alarm.isEnabled,
                onCheckedChange = onToggle
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlarmEditor(
    alarmToEdit: AlarmItem? = null,
    onDismiss: () -> Unit,
    onSave: (AlarmItem) -> Unit
) {
    val initialHour = alarmToEdit?.hour ?: 8
    val initialMinute = alarmToEdit?.minute ?: 15
    val timePickerState = rememberTimePickerState(initialHour = initialHour, initialMinute = initialMinute, is24Hour = false)

    var label by remember { mutableStateOf(alarmToEdit?.label ?: "기상") }
    var selectedDays by remember { mutableStateOf(alarmToEdit?.days ?: "월, 화, 수, 목, 금") }
    var isAlarmSoundEnabled by remember { mutableStateOf(true) }
    var isVibrationEnabled by remember { mutableStateOf(true) }
    var isVoiceEnabled by remember { mutableStateOf(false) }
    var memo by remember { mutableStateOf(alarmToEdit?.memo ?: "") }
    var isEnabled by remember { mutableStateOf(alarmToEdit?.isEnabled ?: true) }

    val saveAndDismiss = {
        val updatedAlarm = AlarmItem(
            id = alarmToEdit?.id ?: System.currentTimeMillis().toString(),
            hour = timePickerState.hour,
            minute = timePickerState.minute,
            days = selectedDays,
            label = label,
            isEnabled = isEnabled,
            memo = memo
        )
        onSave(updatedAlarm)
        onDismiss()
    }

    Dialog(
        onDismissRequest = saveAndDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Scaffold(
            modifier = Modifier.navigationBarsPadding(),
            topBar = {
                TopAppBar(
                    title = { Text("알람 설정", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = saveAndDismiss) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        }
                    },
                    actions = {
                        if (alarmToEdit != null) {
                            IconButton(onClick = { /* Delete Logic */ }) {
                                Icon(Icons.Default.Delete, contentDescription = "Delete")
                            }
                        }
                        Switch(checked = isEnabled, onCheckedChange = { isEnabled = it })
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Label Section
                Text("레이블", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                TextField(
                    value = label,
                    onValueChange = { label = it },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Text("☀️") },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    placeholder = { Text("알람 이름", color = MaterialTheme.colorScheme.onSurfaceVariant) }
                )


                // Time Picker Section
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    TimeInput(
                        state = timePickerState,
                        colors = TimePickerDefaults.colors(
                            clockDialColor = MaterialTheme.colorScheme.surfaceVariant,
                            selectorColor = MaterialTheme.colorScheme.primary,
                            periodSelectorBorderColor = MaterialTheme.colorScheme.outline,
                            periodSelectorSelectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            timeSelectorSelectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            timeSelectorUnselectedContainerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    )
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                // Repeat Section
                Column {
                    Text("반복", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("요일 선택", style = MaterialTheme.typography.bodyLarge)
                    Spacer(modifier = Modifier.height(16.dp))
                    WeekdaySelector(selectedDays) { selectedDays = it }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                // Alarm Section (Sound, Vibration)
                Text("알람", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("알람 소리 사용")
                    Switch(checked = isAlarmSoundEnabled, onCheckedChange = { isAlarmSoundEnabled = it })
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("진동")
                    Switch(checked = isVibrationEnabled, onCheckedChange = { isVibrationEnabled = it })
                }


                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                // Voice Alarm
                Text("음성 시간 알림", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("음성 시간 알림 사용")
                    Switch(checked = isVoiceEnabled, onCheckedChange = { isVoiceEnabled = it })
                }


                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                // Snooze
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("알람 미루기", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                    NavigableRow(title = "알람 미루기 최대 횟수", value = "사용 안함", onClick = {})
                    NavigableRow(title = "알람 미루기 간격", value = "1분", onClick = {})
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f))

                // Memo / Etc
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("기타", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
                    TextField(
                        value = memo,
                        onValueChange = { memo = it },
                        modifier = Modifier.fillMaxWidth(),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.Transparent,
                            unfocusedContainerColor = Color.Transparent,
                            focusedIndicatorColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unfocusedIndicatorColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        placeholder = { Text("알림 화면에 표시됩니다.", color = MaterialTheme.colorScheme.onSurfaceVariant) },
                        label = { Text("메모", color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    )
                    NavigableRow(title = "휴가모드에서도 실행", value = "사용 안함", onClick = {})
                }
            }
        }
    }
}

@Composable
fun WeekdaySelector(selectedDays: String, onSelectionChanged: (String) -> Unit) {
    val days = listOf("월", "화", "수", "목", "금", "토", "일")
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        days.forEach { day ->
            val isSelected = selectedDays.contains(day)
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
                    .clickable {
                        // Simple toggle logic for demo
                        val newSelection = if (isSelected) {
                            selectedDays.replace(day, "").replace(", ,", ",").trim(',')
                        } else {
                            if (selectedDays.isEmpty()) day else "$selectedDays, $day"
                        }
                        onSelectionChanged(newSelection)
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = day,
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun NavigableRow(title: String, value: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(text = title, style = MaterialTheme.typography.bodyLarge)
            Text(text = value, color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
