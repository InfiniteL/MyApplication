package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.alarm.AlarmScreen
import com.example.myapplication.ui.clock.WorldClockScreen
import com.example.myapplication.ui.navigation.BottomNavigationBar
import com.example.myapplication.ui.navigation.BottomNavItem
import com.example.myapplication.ui.settings.SettingsScreen
import com.example.myapplication.ui.stopwatch.StopwatchScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.timer.TimerScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    
    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomNavItem.Alarm.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomNavItem.Alarm.route) { AlarmScreen() }
            composable(BottomNavItem.Weather.route) { com.example.myapplication.ui.weather.WeatherScreen() } // Added Weather Route
            composable(BottomNavItem.WorldClock.route) { WorldClockScreen() }
            composable(BottomNavItem.Timer.route) { TimerScreen() }
            composable(BottomNavItem.Stopwatch.route) { StopwatchScreen() }
            composable(BottomNavItem.Settings.route) { SettingsScreen() }
        }
    }
}