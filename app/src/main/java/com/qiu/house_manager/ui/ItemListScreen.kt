

@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.qiu.house_manager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiu.house_manager.data.Item

@Composable
fun ItemListScreen(
    items: List<Item>,
    onAddClick: () -> Unit,
    onItemClick: (Item) -> Unit,
    onNavChange: (Int) -> Unit,
    selectedNav: Int
) {
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(Icons.Default.Add, contentDescription = "添加物品")
            }
        },
        bottomBar = {
            BottomNavigationBar(selectedNav, onNavChange)
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(items.size) { idx ->
                ItemCard(item = items[idx], onClick = { onItemClick(items[idx]) })
            }
        }
    }
}

@Composable
fun ItemCard(item: Item, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            // TODO: 加载图片，暂用占位图
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .background(Color.LightGray, RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(text = item.category, fontSize = 14.sp, color = Color.Gray)
                Text(text = "位置ID: ${item.locationId}", fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Composable
fun BottomNavigationBar(selected: Int, onNavChange: (Int) -> Unit) {
    NavigationBar {
        NavigationBarItem(
            selected = selected == 0,
            onClick = { onNavChange(0) },
            icon = { Icon(Icons.Default.List, contentDescription = "物品") },
            label = { Text("物品") }
        )
        NavigationBarItem(
            selected = selected == 1,
            onClick = { onNavChange(1) },
            icon = { Icon(Icons.Default.Place, contentDescription = "位置") },
            label = { Text("位置") }
        )
        NavigationBarItem(
            selected = selected == 2,
            onClick = { onNavChange(2) },
            icon = { Icon(Icons.Default.BarChart, contentDescription = "统计") },
            label = { Text("统计") }
        )
    }
}