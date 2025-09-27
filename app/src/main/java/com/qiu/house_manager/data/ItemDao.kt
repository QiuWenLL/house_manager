package com.qiu.house_manager.data

import androidx.room.*

@Dao
interface ItemDao {
    @Query("SELECT * FROM Item ORDER BY createdTime DESC")
    suspend fun getAll(): List<Item>

    @Query("SELECT * FROM Item WHERE id = :id")
    suspend fun getById(id: Long): Item?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: Item): Long

    @Update
    suspend fun update(item: Item)

    @Delete
    suspend fun delete(item: Item)
}