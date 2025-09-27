
@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.qiu.house_manager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiu.house_manager.data.Location

@Composable
fun LocationManagerScreen(
    locations: List<Location>,
    onAddLocation: () -> Unit,
    onEditLocation: (Location) -> Unit,
    onDeleteLocation: (Location) -> Unit,
    onLocationClick: (Location) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("位置管理") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddLocation) {
                Icon(Icons.Default.Add, contentDescription = "添加位置")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            items(locations.size) { idx ->
                LocationCard(
                    location = locations[idx],
                    onEdit = { onEditLocation(locations[idx]) },
                    onDelete = { onDeleteLocation(locations[idx]) },
                    onClick = { onLocationClick(locations[idx]) }
                )
            }
        }
    }
}

@Composable
fun LocationCard(
    location: Location,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = location.name, fontSize = 18.sp, color = Color.Black)
                if (location.parentId != null) {
                    Text(text = "父空间ID: ${location.parentId}", fontSize = 12.sp, color = Color.Gray)
                }
            }
            IconButton(onClick = onEdit) {
                Icon(Icons.Default.Edit, contentDescription = "编辑")
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "删除")
            }
        }
    }
}