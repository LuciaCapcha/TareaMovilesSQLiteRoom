package com.example.uesanapp.data.repository

import com.example.uesanapp.data.local.RatingDao
import com.example.uesanapp.data.local.RatingEntity
import kotlinx.coroutines.flow.Flow

class RatingRepository(private val dao: RatingDao) {

    val ratings: Flow<List<RatingEntity>> = dao.observeAll()

    suspend fun setRating(itemName: String, stars: Int) {
        dao.upsert(RatingEntity(itemName = itemName, stars = stars))
    }

    suspend fun clearRating(itemName: String) {
        dao.delete(itemName)
    }
}
