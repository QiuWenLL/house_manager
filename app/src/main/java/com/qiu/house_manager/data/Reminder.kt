package com.qiu.house_manager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Reminder(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val itemId: Long,
    val type: String, // 闲置/季节/自定义
    val triggerTime: Long,
    val message: String
)