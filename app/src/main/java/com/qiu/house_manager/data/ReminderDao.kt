package com.qiu.house_manager.data

import androidx.room.*

@Dao
interface ReminderDao {
    @Query("SELECT * FROM Reminder WHERE itemId = :itemId")
    suspend fun getRemindersForItem(itemId: Long): List<Reminder>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(reminder: Reminder): Long

    @Update
    suspend fun update(reminder: Reminder)

    @Delete
    suspend fun delete(reminder: Reminder)
}