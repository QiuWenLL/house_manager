package com.qiu.house_manager.data

import androidx.room.*

@Dao
interface LocationDao {
    @Query("SELECT * FROM Location ORDER BY id DESC")
    suspend fun getAll(): List<Location>

    @Query("SELECT * FROM Location WHERE id = :id")
    suspend fun getById(id: Long): Location?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(location: Location): Long

    @Update
    suspend fun update(location: Location)

    @Delete
    suspend fun delete(location: Location)
}