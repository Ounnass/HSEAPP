package com.example.hse.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.hse.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen() {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Safety Reports", style = Typography.titleLarge) },
                actions = {
                    IconButton(onClick = { 
                        Toast.makeText(context, "Filters clicked", Toast.LENGTH_SHORT).show()
                    }) {
                        Icon(Icons.Default.FilterList, contentDescription = "Filter")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text("Statistics Overview", style = Typography.titleMedium)
            
            // Placeholder for Charts
            ChartPlaceholder("Incidents per Month (Bar Chart)")
            ChartPlaceholder("Incident Types (Pie Chart)")

            Text("Export Reports", style = Typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ExportButton("PDF", Modifier.weight(1f)) {
                    Toast.makeText(context, "Exporting as PDF...", Toast.LENGTH_SHORT).show()
                }
                ExportButton("Excel", Modifier.weight(1f)) {
                    Toast.makeText(context, "Exporting as Excel...", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

@Composable
fun ChartPlaceholder(label: String) {
    Card(
        modifier = Modifier.fillMaxWidth().height(200.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(label, style = Typography.bodyMedium, color = Color.Gray)
                Spacer(modifier = Modifier.height(8.dp))
                // Simulated chart bars
                Row(
                    modifier = Modifier.height(100.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    Box(modifier = Modifier.width(20.dp).height(40.dp).background(PrimaryBlue))
                    Box(modifier = Modifier.width(20.dp).height(80.dp).background(PrimaryBlue))
                    Box(modifier = Modifier.width(20.dp).height(60.dp).background(PrimaryBlue))
                    Box(modifier = Modifier.width(20.dp).height(100.dp).background(PrimaryBlue))
                }
            }
        }
    }
}

@Composable
fun ExportButton(format: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, PrimaryBlue)
    ) {
        Icon(Icons.Default.FileDownload, contentDescription = null, tint = PrimaryBlue)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Export $format", color = PrimaryBlue)
    }
}
