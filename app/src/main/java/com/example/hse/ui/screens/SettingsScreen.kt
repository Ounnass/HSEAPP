package com.example.hse.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.hse.ThemeViewModel
import com.example.hse.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(themeViewModel: ThemeViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Settings", style = Typography.titleLarge) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            UserProfileSection()
            
            Spacer(modifier = Modifier.height(16.dp))
            
            SettingsItem("Language", "English", Icons.Default.Language)
            
            // Theme Switcher
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.Transparent
            ) {
                Row(
                    modifier = Modifier.padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.DarkMode, contentDescription = null, tint = Color.Gray)
                    Spacer(modifier = Modifier.width(16.dp))
                    Text("Dark Mode", style = Typography.bodyMedium, modifier = Modifier.weight(1f))
                    Switch(
                        checked = themeViewModel.isDarkTheme,
                        onCheckedChange = { themeViewModel.toggleTheme() }
                    )
                }
            }

            SettingsItem("Permissions Overview", null, Icons.Default.Security)
            SettingsItem("Sync Data", "Last synced: 2m ago", Icons.Default.Sync)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Button(
                onClick = { /* Logout */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = DangerRed)
            ) {
                Text("LOGOUT", style = Typography.labelSmall.copy(color = Color.White))
            }
        }
    }
}

@Composable
fun UserProfileSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(64.dp),
            shape = MaterialTheme.shapes.medium,
            color = PrimaryBlue.copy(alpha = 0.1f)
        ) {
            Icon(
                Icons.Default.AccountCircle,
                contentDescription = null,
                modifier = Modifier.padding(8.dp),
                tint = PrimaryBlue
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text("Hocein", style = Typography.titleMedium)
            Text("Safety Inspector", style = Typography.bodyMedium, color = Color.Gray)
        }
    }
}

@Composable
fun SettingsItem(title: String, value: String?, icon: ImageVector) {
    Surface(
        onClick = { /* Navigate */ },
        modifier = Modifier.fillMaxWidth(),
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier.padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, style = Typography.bodyMedium)
                if (value != null) {
                    Text(value, style = Typography.labelSmall, color = Color.Gray)
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.LightGray)
        }
    }
}
