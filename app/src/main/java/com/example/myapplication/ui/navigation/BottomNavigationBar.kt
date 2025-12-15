package com.example.myapplication.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Alarm
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Alarm : BottomNavItem("alarm", Icons.Default.Alarm, "알람")
    object Weather : BottomNavItem("weather", Icons.Default.Cloud, "날씨") // Added Weather
    object WorldClock : BottomNavItem("world_clock", Icons.Default.Public, "시계")
    object Timer : BottomNavItem("timer", Icons.Default.HourglassEmpty, "타이머")
    object Stopwatch : BottomNavItem("stopwatch", Icons.Default.Timer, "스톱워치")
    object Settings : BottomNavItem("settings", Icons.Default.Settings, "더보기")
}

@Composable
fun BottomNavigationBar(navController: NavController) {
    val items = listOf(
        BottomNavItem.Alarm,
        BottomNavItem.Weather,
        BottomNavItem.WorldClock,
        BottomNavItem.Timer,
        BottomNavItem.Stopwatch,
        BottomNavItem.Settings
    )

    NavigationBar {
        val navBackStackEntry = navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry.value?.destination?.route

        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = currentRoute == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}
