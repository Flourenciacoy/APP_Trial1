package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Screen1) {
        composable<Screen.Screen1> { Screen1(navController) }
        composable<Screen.Screen2> { Screen2(navController) }
        composable<Screen.Screen3> { Screen3(navController) }
    }
}

@Composable
fun AppScreenContainer(
    title: String,
    icon: ImageVector,
    navController: NavController,
    currentScreen: Screen,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()), // Added for scrollability
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            // horizontalArrangement = Arrangement.Center, // Adjusted for title alignment
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(imageVector = icon, contentDescription = title, modifier = Modifier.size(36.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = title, style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold))
        }
        Divider(modifier = Modifier.padding(vertical = 16.dp))

        Column(
            modifier = Modifier.fillMaxWidth(), // Changed from weight(1f) to allow natural sizing
            horizontalAlignment = Alignment.CenterHorizontally,
            // verticalArrangement = Arrangement.Center // Removed to allow top alignment
        ) {
            content()
        }

        Spacer(modifier = Modifier.weight(1f)) // Pushes buttons to the bottom

        Text("Navigate to:", style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(bottom = 8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (currentScreen != Screen.Screen1) {
                Button(onClick = { navController.navigate(Screen.Screen1) }, modifier = Modifier.weight(1f)) {
                    Text("Home")
                }
            }
            if (currentScreen != Screen.Screen2) {
                Button(onClick = { navController.navigate(Screen.Screen2) }, modifier = Modifier.weight(1f)) {
                    Text("Profile")
                }
            }
            if (currentScreen != Screen.Screen3) {
                Button(onClick = { navController.navigate(Screen.Screen3) }, modifier = Modifier.weight(1f)) {
                    Text("Settings")
                }
            }
        }
    }
}

@Composable
fun Screen1(navController: NavController) {
    AppScreenContainer(
        title = "Home Dashboard",
        icon = Icons.Filled.Home,
        navController = navController,
        currentScreen = Screen.Screen1
    ) {
        Text(
            "Welcome Back, User!",
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Text(
            "Quick Actions:",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp)
        )
        QuickActionItem(icon = Icons.Filled.List, text = "View Dashboard") // Corrected: List (alternative for Dashboard)
        QuickActionItem(icon = Icons.Filled.MailOutline, text = "Check Messages (3 new)")
        QuickActionItem(icon = Icons.Filled.DateRange, text = "Latest News & Updates") // Corrected: DateRange (alternative for Newspaper)
        QuickActionItem(icon = Icons.Filled.Star, text = "Upcoming Events") // Corrected: Star (alternative for Event)
    }
}

@Composable
fun QuickActionItem(icon: ImageVector, text: String) {
    OutlinedButton(
        onClick = { /* TODO: Implement action */ },
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            Icon(imageVector = icon, contentDescription = text, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(text)
        }
    }
}

@Composable
fun Screen2(navController: NavController) {
    AppScreenContainer(
        title = "User Profile",
        icon = Icons.Filled.AccountCircle,
        navController = navController,
        currentScreen = Screen.Screen2
    ) {
        Icon(
            imageVector = Icons.Filled.Person, // Corrected: Person (alternative for PersonPin)
            contentDescription = "User Avatar",
            modifier = Modifier.size(120.dp).padding(bottom = 16.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Text("Flourencia Calista", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("@flourencia.calista", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            "Computer Science Student | Android Enthusiast | Coffee Lover",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        ProfileInfoRow(icon = Icons.Filled.LocationOn, label = "Location", value = "Malang, Indonesia") // Corrected: LocationOn (alternative for LocationCity)
        ProfileInfoRow(icon = Icons.Filled.Info, label = "Occupation", value = "Student") // Corrected: Info (alternative for Work)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { /* TODO: Implement edit profile */ }) {
            Text("Edit Profile")
        }
    }
}

@Composable
fun ProfileInfoRow(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = label, modifier = Modifier.size(20.dp), tint = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(modifier = Modifier.width(16.dp))
        Text("$label: ", fontWeight = FontWeight.SemiBold)
        Text(value)
    }
}


@Composable
fun Screen3(navController: NavController) {
    var notificationsEnabled by remember { mutableStateOf(true) }
    // var darkModeEnabled by remember { mutableStateOf(false) } // Removed dark mode state

    AppScreenContainer(
        title = "Application Settings",
        icon = Icons.Filled.Settings,
        navController = navController,
        currentScreen = Screen.Screen3
    ) {
        SettingItemToggle(
            title = "Enable Notifications",
            icon = Icons.Filled.Notifications,
            checked = notificationsEnabled,
            onCheckedChanged = { notificationsEnabled = it }
        )
        // Removed Dark Mode Toggle
        Divider(modifier = Modifier.padding(vertical = 16.dp))
        SettingItemButton(
            title = "Account Settings",
            icon = Icons.Filled.AccountBox, // Corrected: AccountBox (alternative for ManageAccounts)
            onClick = { /* TODO: Navigate to Account Settings */ }
        )
        SettingItemButton(
            title = "Privacy Policy",
            icon = Icons.Filled.Lock, // Corrected: Lock (alternative for PrivacyTip)
            onClick = { /* TODO: Show Privacy Policy */ }
        )
        SettingItemButton(
            title = "Change Password",
            icon = Icons.Filled.Lock, // Corrected: Lock (alternative for Password)
            onClick = { /* TODO: Navigate to Change Password */ }
        )
        SettingItemButton(
            title = "Log Out",
            icon = Icons.Filled.ExitToApp, // Corrected: ExitToApp (alternative for Logout)
            onClick = { /* TODO: Implement logout */ },
            tint = MaterialTheme.colorScheme.error
        )

    }
}

@Composable
fun SettingItemToggle(
    title: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChanged: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = icon, contentDescription = title, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChanged)
    }
}

@Composable
fun SettingItemButton(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit,
    tint: androidx.compose.ui.graphics.Color = LocalContentColor.current
) {
    TextButton(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(imageVector = icon, contentDescription = title, modifier = Modifier.size(24.dp), tint = tint)
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, style = MaterialTheme.typography.bodyLarge, color = tint)
        }
    }
}

