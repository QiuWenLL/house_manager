package com.qiu.house_manager.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Item::class, Location::class, Category::class, ItemViewLog::class, Reminder::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
    abstract fun locationDao(): LocationDao
    abstract fun categoryDao(): CategoryDao
    abstract fun itemViewLogDao(): ItemViewLogDao
    abstract fun reminderDao(): ReminderDao
}