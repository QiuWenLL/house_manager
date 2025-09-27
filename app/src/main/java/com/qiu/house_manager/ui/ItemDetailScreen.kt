


@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.qiu.house_manager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.qiu.house_manager.data.Item

@Composable
fun ItemDetailScreen(
    item: Item,
    locationName: String = "",
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("物品详情") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "返回")
                    }
                }
            )
        },
        floatingActionButton = {
            Row(modifier = Modifier.padding(end = 16.dp)) {
                FloatingActionButton(onClick = onEdit, containerColor = Color(0xFF90CAF9)) {
                    Icon(Icons.Default.Edit, contentDescription = "编辑")
                }
                Spacer(modifier = Modifier.width(16.dp))
                FloatingActionButton(onClick = onDelete, containerColor = Color(0xFFFFCDD2)) {
                    Icon(Icons.Default.Delete, contentDescription = "删除")
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // TODO: 加载大图
            Box(
                modifier = Modifier
                    .size(180.dp)
                    .background(Color.LightGray, RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                // Image(...) 
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(text = item.name, fontSize = 24.sp, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "类别：${item.category}", fontSize = 16.sp, color = Color.DarkGray)
            Text(text = "位置：$locationName", fontSize = 16.sp, color = Color.DarkGray)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "备注：${item.remark}", fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "创建时间：${item.createdTime}", fontSize = 12.sp, color = Color.LightGray)
            Text(text = "上次查看：${item.lastViewedTime}", fontSize = 12.sp, color = Color.LightGray)
            Text(text = "上次移动：${item.lastMovedTime}", fontSize = 12.sp, color = Color.LightGray)
        }
    }
}