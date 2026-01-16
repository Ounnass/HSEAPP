package com.example.hse.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.hse.ui.theme.*

data class Audit(val id: String, val title: String, val progress: Float, val status: String, val inspector: String, val date: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuditScreen() {
    val audits = listOf(
        Audit("1", "Weekly Site Inspection", 0.75f, "Pending", "John Doe", "2023-10-25"),
        Audit("2", "Fire Safety Audit", 1.0f, "Completed", "Jane Smith", "2023-10-24"),
        Audit("3", "Equipment Check", 0.3f, "Pending", "John Doe", "2023-10-23")
    )

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Audits & Inspections", style = Typography.titleLarge) })
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(audits) { audit ->
                AuditCard(audit)
            }
        }
    }
}

@Composable
fun AuditCard(audit: Audit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(audit.title, style = Typography.titleMedium)
                StatusBadge(audit.status)
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            LinearProgressIndicator(
                progress = { audit.progress },
                modifier = Modifier.fillMaxWidth(),
                color = if (audit.progress == 1f) SuccessGreen else PrimaryBlue,
                trackColor = LightGrey
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.Gray)
                Spacer(modifier = Modifier.width(4.dp))
                Text(audit.inspector, style = Typography.bodyMedium, color = Color.Gray)
                Spacer(modifier = Modifier.weight(1f))
                Text(audit.date, style = Typography.labelSmall, color = Color.Gray)
            }
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val color = if (status == "Completed") SuccessGreen else WarningOrange
    Surface(
        color = color.copy(alpha = 0.1f),
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = status.uppercase(),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = Typography.labelSmall,
            color = color
        )
    }
}
