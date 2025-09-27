package com.qiu.house_manager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ItemViewLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val itemId: Long,
    val viewTime: Long = System.currentTimeMillis()
)