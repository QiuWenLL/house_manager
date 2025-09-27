
@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.qiu.house_manager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// 统计与提醒页
@Composable
fun StatsAndRemindersScreen(
    idleItems: List<String>, // 闲置物品
    seasonalReminders: List<String>, // 季节提醒
    usageStats: List<Pair<String, Int>>, // 分类使用频率
    onItemClick: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("统计与提醒") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text("闲置提醒", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            LazyColumn(modifier = Modifier.heightIn(max = 120.dp)) {
                items(idleItems.size) { idx ->
                    ReminderCard(text = idleItems[idx], onClick = { onItemClick(idleItems[idx]) })
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("季节提醒", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            LazyColumn(modifier = Modifier.heightIn(max = 120.dp)) {
                items(seasonalReminders.size) { idx ->
                    ReminderCard(text = seasonalReminders[idx], onClick = { onItemClick(seasonalReminders[idx]) })
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("使用频率统计", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(usageStats.size) { idx ->
                    val (category, count) = usageStats[idx]
                    StatCard(category = category, count = count)
                }
            }
        }
    }
}

@Composable
fun ReminderCard(text: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.Notifications, contentDescription = null, tint = Color(0xFFFFA000))
            Spacer(modifier = Modifier.width(12.dp))
            Text(text, fontSize = 16.sp)
        }
    }
}

@Composable
fun StatCard(category: String, count: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(category, fontSize = 16.sp, modifier = Modifier.weight(1f))
            Text("$count 件", fontSize = 16.sp, color = Color(0xFF1976D2))
        }
    }
}