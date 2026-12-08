package com.filemanager.pro

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen(onLock: () -> Unit) {
    var selectedTab by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0A0F))
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF1A1A2E))
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Dashboard",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Button(
                onClick = onLock,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE94560))
            ) {
                Text("Lock", color = Color.White)
            }
        }

        // Menu Items
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { DashboardCard("🎙️", "Voice Recording", "Tap to start recording", Color(0xFFE94560)) }
            item { DashboardCard("📅", "Recording Schedule", "Auto schedule management", Color(0xFF0F3460)) }
            item { DashboardCard("☁️", "Cloud Backup", "Firebase sync status", Color(0xFF16213E)) }
            item { DashboardCard("📋", "Recording History", "All saved recordings", Color(0xFF0F3460)) }
            item { DashboardCard("📤", "Upload History", "Pending & completed", Color(0xFF16213E)) }
            item { DashboardCard("💾", "Storage Management", "Local & cloud storage", Color(0xFF0F3460)) }
            item { DashboardCard("📊", "Reports", "Statistics & analytics", Color(0xFF16213E)) }
            item { DashboardCard("⚙️", "Settings", "App configuration", Color(0xFF0F3460)) }
            item { DashboardCard("🔒", "Privacy & Security", "PIN & security settings", Color(0xFFE94560)) }
        }
    }
}

@Composable
fun DashboardCard(
    emoji: String,
    title: String,
    subtitle: String,
    color: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = emoji, fontSize = 36.sp)
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = title,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitle,
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 13.sp
                )
            }
        }
    }
}
