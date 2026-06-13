package com.example.uesanapp.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface RatingDao {

    @Query("SELECT * FROM ratings")
    fun observeAll(): Flow<List<RatingEntity>>

    @Query("SELECT * FROM ratings WHERE itemName = :itemName LIMIT 1")
    suspend fun getByName(itemName: String): RatingEntity?

    @Upsert
    suspend fun upsert(rating: RatingEntity)

    @Query("DELETE FROM ratings WHERE itemName = :itemName")
    suspend fun delete(itemName: String)
}
