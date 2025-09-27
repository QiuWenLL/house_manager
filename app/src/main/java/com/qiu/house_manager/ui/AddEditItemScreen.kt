@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
package com.qiu.house_manager.ui

import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.qiu.house_manager.data.Item

@Composable
fun AddEditItemScreen(
    item: Item? = null,
    locations: List<String> = emptyList(),
    categories: List<String> = emptyList(),
    onSave: (String, String, String, String, Uri?) -> Unit,
    onCancel: () -> Unit
) {
    var name by remember { mutableStateOf(TextFieldValue(item?.name ?: "")) }
    var category by remember { mutableStateOf(item?.category ?: "") }
    var location by remember { mutableStateOf(item?.locationId?.toString() ?: "") }
    var remark by remember { mutableStateOf(TextFieldValue(item?.remark ?: "")) }
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var showCategoryMenu by remember { mutableStateOf(false) }
    var showLocationMenu by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .background(Color.LightGray, RoundedCornerShape(12.dp))
                .clickable { /* TODO: 打开相机或相册 */ },
            contentAlignment = Alignment.Center
        ) {
            if (imageUri != null) {
                // TODO: 加载图片
                // Image(painter = rememberImagePainter(imageUri), ...)
            } else {
                Icon(Icons.Default.AddAPhoto, contentDescription = "添加图片", tint = Color.DarkGray, modifier = Modifier.size(48.dp))
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("物品名称") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        ExposedDropdownMenuBox(
            expanded = showCategoryMenu,
            onExpandedChange = { showCategoryMenu = !showCategoryMenu }
        ) {
            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("类别") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCategoryMenu) }
            )
            ExposedDropdownMenu(
                expanded = showCategoryMenu,
                onDismissRequest = { showCategoryMenu = false }
            ) {
                categories.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            category = it
                            showCategoryMenu = false
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        ExposedDropdownMenuBox(
            expanded = showLocationMenu,
            onExpandedChange = { showLocationMenu = !showLocationMenu }
        ) {
            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("存放位置") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showLocationMenu) }
            )
            ExposedDropdownMenu(
                expanded = showLocationMenu,
                onDismissRequest = { showLocationMenu = false }
            ) {
                locations.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            location = it
                            showLocationMenu = false
                        }
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = remark,
            onValueChange = { remark = it },
            label = { Text("备注") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(onClick = onCancel, colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray)) {
                Text("取消")
            }
            Button(
                onClick = {
                    onSave(name.text, category, location, remark.text, imageUri)
                },
                enabled = name.text.isNotBlank() && category.isNotBlank() && location.isNotBlank()
            ) {
                Text("保存")
            }
        }
    }
}