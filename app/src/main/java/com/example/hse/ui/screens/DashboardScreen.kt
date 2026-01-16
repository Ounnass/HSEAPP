package com.example.hse.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.hse.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen() {
    val context = LocalContext.current
    
    // State for permissions
    var cameraStatus by remember { mutableStateOf("Checking...") }
    var locationStatus by remember { mutableStateOf("Checking...") }
    var notificationStatus by remember { mutableStateOf("Checking...") }
    var phoneStatus by remember { mutableStateOf("Checking...") }

    // Update statuses
    LaunchedEffect(Unit) {
        cameraStatus = getPermissionLabel(context, Manifest.permission.CAMERA)
        locationStatus = getPermissionLabel(context, Manifest.permission.ACCESS_FINE_LOCATION)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            notificationStatus = getPermissionLabel(context, Manifest.permission.POST_NOTIFICATIONS)
        } else {
            notificationStatus = "Granted (Legacy)"
        }
        phoneStatus = getPermissionLabel(context, Manifest.permission.READ_PHONE_STATE)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.HealthAndSafety, contentDescription = null, tint = PrimaryBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("HSE Mobile", style = Typography.titleLarge)
                    }
                },
                actions = {
                    TextButton(onClick = { /* Site selector */ }) {
                        Text("Site: HQ - Dubai", style = Typography.labelSmall)
                        Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("Overview", style = Typography.titleLarge, modifier = Modifier.padding(bottom = 16.dp))
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.height(240.dp)
            ) {
                item { KPICard("Total Incidents", "12", Icons.Default.Warning, DangerRed) }
                item { KPICard("Safety Score", "94%", Icons.Default.Shield, SuccessGreen) }
                item { KPICard("Open Audits", "5", Icons.Default.FactCheck, WarningOrange) }
                item { KPICard("Compliance", "88%", Icons.Default.Gavel, PrimaryBlue) }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text("Permissions Status", style = Typography.titleMedium, modifier = Modifier.padding(bottom = 16.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                PermissionCard("Camera", cameraStatus, Icons.Default.CameraAlt, getStatusColor(cameraStatus))
                PermissionCard("Location", locationStatus, Icons.Default.LocationOn, getStatusColor(locationStatus))
                PermissionCard("Notifications", notificationStatus, Icons.Default.Notifications, getStatusColor(notificationStatus))
                PermissionCard("Phone", phoneStatus, Icons.Default.Phone, getStatusColor(phoneStatus))
            }
        }
    }
}

private fun getPermissionLabel(context: Context, permission: String): String {
    return if (ContextCompat.checkSelfPermission(context, permission) == PackageManager.PERMISSION_GRANTED) {
        "Granted"
    } else {
        "Denied"
    }
}

private fun getStatusColor(status: String): Color {
    return when (status) {
        "Granted", "Granted (Legacy)" -> SuccessGreen
        "Denied" -> DangerRed
        else -> WarningOrange
    }
}

@Composable
fun KPICard(title: String, value: String, icon: ImageVector, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Icon(icon, contentDescription = null, tint = color)
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, style = Typography.titleLarge, fontWeight = FontWeight.Bold, color = color)
            Text(title, style = Typography.bodyMedium, color = Color.Gray)
        }
    }
}

@Composable
fun PermissionCard(title: String, status: String, icon: ImageVector, color: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.1f)),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = color)
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, style = Typography.titleMedium, color = color)
                Text(status, style = Typography.labelSmall, color = color.copy(alpha = 0.8f))
            }
        }
    }
}
