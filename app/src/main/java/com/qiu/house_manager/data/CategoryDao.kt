package com.qiu.house_manager.data

import androidx.room.*

@Dao
interface CategoryDao {
    @Query("SELECT * FROM Category ORDER BY id DESC")
    suspend fun getAll(): List<Category>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(category: Category): Long

    @Update
    suspend fun update(category: Category)

    @Delete
    suspend fun delete(category: Category)
}