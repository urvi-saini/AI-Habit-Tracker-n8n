package com.habittracker.presentation
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.compose.*
import com.habittracker.presentation.screens.*
@Composable
fun HabitTrackerApp() {
    var theme by remember { mutableStateOf("System") }
    val dark = when(theme) { "Dark" -> true; "Light" -> false; else -> isSystemInDarkTheme() }
    MaterialTheme(colorScheme = if(dark) darkColorScheme() else lightColorScheme()) {
        val nav = rememberNavController()
        NavHost(nav, startDestination="dashboard") {
            composable("dashboard") { DashboardScreen(nav) }
            composable("habits") { HabitScreen(nav) }
            composable("calendar") { CalendarScreen(nav) }
            composable("statistics") { StatisticsScreen(nav) }
            composable("journal") { JournalScreen(nav) }
            composable("settings") { SettingsScreen(nav, theme) { theme = it } }
            composable("notifications") { NotificationsScreen(nav) }
            composable("import_export") { ImportExportScreen(nav) }
            composable("backup_restore") { BackupRestoreScreen(nav) }
            composable("achievements") { AchievementsScreen(nav) }
        }
    }
}
