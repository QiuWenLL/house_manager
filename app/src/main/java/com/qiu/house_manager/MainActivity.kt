package com.qiu.house_manager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.qiu.house_manager.data.Item
import com.qiu.house_manager.ui.ItemListScreen
import com.qiu.house_manager.ui.theme.House_managerTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            House_managerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    // 用于演示的物品列表
    var items by remember { mutableStateOf(listOf<Item>()) }
    var nextId by remember { mutableStateOf(1L) }

    ItemListScreen(
        items = items,
        onAddClick = {
            // 简单添加一个演示物品
            val newItem = Item(
                id = nextId,
                name = "新物品$nextId",
                category = "默认分类",
                locationId = 0L,
                imagePath = "",
                remark = "",
                createdTime = System.currentTimeMillis(),
                lastViewedTime = System.currentTimeMillis(),
                lastMovedTime = System.currentTimeMillis()
            )
            items = items + newItem
            nextId++
        },
        onItemClick = {},
        onNavChange = {},
        selectedNav = 0
    )
}
