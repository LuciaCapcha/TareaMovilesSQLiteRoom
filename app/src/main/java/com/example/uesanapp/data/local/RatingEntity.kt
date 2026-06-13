package com.example.uesanapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ratings")
data class RatingEntity(
    @PrimaryKey
    val itemName: String,
    val stars: Int,
    val updatedAt: Long = System.currentTimeMillis()
)
