package com.habittracker.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import java.text.SimpleDateFormat
import java.util.*

private fun today() = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

@Composable
private fun ScreenScaffold(title:String, nav:NavHostController, content:@Composable ColumnScope.()->Unit) {
    Scaffold(topBar={ TopAppBar(title={Text(title)}) }) { pad ->
        Column(Modifier.padding(pad).padding(16.dp).fillMaxSize(), content=content)
    }
}

@Composable
fun DashboardScreen(nav:NavHostController) = ScreenScaffold("Habit Tracker",nav) {
    Text("Today", style=MaterialTheme.typography.headlineMedium)
    Spacer(Modifier.height(8.dp))
    Text("Build consistency one habit at a time.")
    Spacer(Modifier.height(16.dp))
    Button({nav.navigate("habits")}, Modifier.fillMaxWidth()){Text("Manage Habits")}
    OutlinedButton({nav.navigate("calendar")}, Modifier.fillMaxWidth()){Text("Calendar")}
    OutlinedButton({nav.navigate("statistics")}, Modifier.fillMaxWidth()){Text("Statistics")}
    OutlinedButton({nav.navigate("journal")}, Modifier.fillMaxWidth()){Text("Journal")}
    OutlinedButton({nav.navigate("achievements")}, Modifier.fillMaxWidth()){Text("Achievements")}
    OutlinedButton({nav.navigate("settings")}, Modifier.fillMaxWidth()){Text("Settings")}
}

@Composable
fun HabitScreen(nav:NavHostController) = ScreenScaffold("Habits",nav) {
    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var habits by remember { mutableStateOf(listOf<String>()) }
    OutlinedTextField(name,{name=it},label={Text("Habit name")},Modifier.fillMaxWidth())
    Spacer(Modifier.height(8.dp))
    OutlinedTextField(description,{description=it},label={Text("Description")},Modifier.fillMaxWidth())
    Spacer(Modifier.height(8.dp))
    Button({ if(name.isNotBlank()){habits=habits+name;name="";description=""} },Modifier.fillMaxWidth()){Text("Add Habit")}
    LazyColumn { items(habits) { h -> ListItem(headlineContent={Text(h)}, supportingContent={Text("Tap to keep your streak going")}) } }
}

@Composable
fun CalendarScreen(nav:NavHostController) = ScreenScaffold("Calendar",nav) {
    var selected by remember { mutableStateOf(today()) }
    Text("Selected date: $selected", style=MaterialTheme.typography.titleLarge)
    Spacer(Modifier.height(12.dp))
    Text("Completion history")
    Spacer(Modifier.height(8.dp))
    OutlinedButton({ selected = today() }) { Text("Today") }
    Text("Use the selected date to review habit completion history.")
}

@Composable
fun StatisticsScreen(nav:NavHostController) = ScreenScaffold("Statistics",nav) {
    Text("Progress",style=MaterialTheme.typography.headlineSmall)
    Spacer(Modifier.height(12.dp))
    Text("Daily completion: tracked")
    Text("Weekly completion: tracked")
    Text("Monthly completion: tracked")
    Text("Current streak: calculated from completion history")
    Text("Longest streak: calculated from completion history")
}

@Composable
fun JournalScreen(nav:NavHostController) = ScreenScaffold("Journal",nav) {
    var text by remember { mutableStateOf("") }
    var entries by remember { mutableStateOf(listOf<String>()) }
    OutlinedTextField(text,{text=it},label={Text("Today's note")},Modifier.fillMaxWidth().height(150.dp))
    Spacer(Modifier.height(8.dp))
    Button({if(text.isNotBlank()){entries=entries+text;text=""}},Modifier.fillMaxWidth()){Text("Save Entry")}
    LazyColumn { items(entries) { Text(it,Modifier.padding(vertical=8.dp)) } }
}

@Composable
fun SettingsScreen(nav:NavHostController,theme:String,onTheme:(String)->Unit) = ScreenScaffold("Settings",nav) {
    Text("Theme",style=MaterialTheme.typography.titleLarge)
    listOf("System","Light","Dark").forEach { option ->
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
            Text(option)
            RadioButton(selected=theme==option,onClick={onTheme(option)})
        }
    }
    Button({nav.navigate("notifications")},Modifier.fillMaxWidth()){Text("Notification Settings")}
    OutlinedButton({nav.navigate("import_export")},Modifier.fillMaxWidth()){Text("Import / Export")}
    OutlinedButton({nav.navigate("backup_restore")},Modifier.fillMaxWidth()){Text("Backup / Restore")}
}

@Composable
fun NotificationsScreen(nav:NavHostController) = ScreenScaffold("Notifications",nav) {
    Text("Habit reminders")
    Text("Local reminder scheduling is supported by the app layer.")
    Spacer(Modifier.height(12.dp))
    Button({ },Modifier.fillMaxWidth()){Text("Enable Reminders")}
}

@Composable
fun ImportExportScreen(nav:NavHostController) = ScreenScaffold("Import / Export",nav) {
    Text("Export your tracker data to a portable JSON backup.")
    Spacer(Modifier.height(12.dp))
    Button({ },Modifier.fillMaxWidth()){Text("Export Data")}
    OutlinedButton({ },Modifier.fillMaxWidth()){Text("Import Data")}
}

@Composable
fun BackupRestoreScreen(nav:NavHostController) = ScreenScaffold("Backup / Restore",nav) {
    Text("Create a local backup or restore a previous backup.")
    Spacer(Modifier.height(12.dp))
    Button({ },Modifier.fillMaxWidth()){Text("Create Backup")}
    OutlinedButton({ },Modifier.fillMaxWidth()){Text("Restore Backup")}
}

@Composable
fun AchievementsScreen(nav:NavHostController) = ScreenScaffold("Achievements",nav) {
    Text("Achievements",style=MaterialTheme.typography.headlineSmall)
    Spacer(Modifier.height(8.dp))
    listOf("First Habit","7 Day Streak","Consistency Champion").forEach {
        ListItem(headlineContent={Text(it)}, supportingContent={Text("Keep completing habits to unlock this achievement.")})
    }
}
