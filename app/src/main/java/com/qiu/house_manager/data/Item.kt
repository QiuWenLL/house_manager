package com.qiu.house_manager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Item(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val category: String,
    val locationId: Long,
    val imagePath: String,
    val remark: String = "",
    val createdTime: Long = System.currentTimeMillis(),
    val lastViewedTime: Long = System.currentTimeMillis(),
    val lastMovedTime: Long = System.currentTimeMillis(),
    val customReminderTime: Long? = null
)