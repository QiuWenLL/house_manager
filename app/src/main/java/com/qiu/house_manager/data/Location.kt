package com.qiu.house_manager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Location(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val parentId: Long? = null, // 支持空间嵌套
    val mapImagePath: String? = null, // 户型图或空间图片
    val mapMarkX: Float? = null, // 标记点坐标
    val mapMarkY: Float? = null
)