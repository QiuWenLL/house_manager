package com.qiu.house_manager.data

import androidx.room.*

@Dao
interface ItemViewLogDao {
    @Query("SELECT * FROM ItemViewLog WHERE itemId = :itemId ORDER BY viewTime DESC")
    suspend fun getLogsForItem(itemId: Long): List<ItemViewLog>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: ItemViewLog): Long
}