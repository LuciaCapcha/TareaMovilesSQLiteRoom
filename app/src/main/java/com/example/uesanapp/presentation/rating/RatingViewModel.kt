package com.example.uesanapp.presentation.rating

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.uesanapp.data.local.AppDatabase
import com.example.uesanapp.data.repository.RatingRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class RatingViewModel(private val repository: RatingRepository) : ViewModel() {

    val ratings: StateFlow<Map<String, Int>> =
        repository.ratings
            .map { list -> list.associate { it.itemName to it.stars } }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyMap()
            )

    val favoriteItem: StateFlow<String?> =
        repository.ratings
            .map { list ->
                list.maxByOrNull { it.stars }?.itemName
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = null
            )

    fun rate(itemName: String, stars: Int) {
        viewModelScope.launch {
            repository.setRating(itemName, stars)
        }
    }

    companion object {
        fun provideFactory(context: Context): ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    val dao = AppDatabase.getInstance(context).ratingDao()
                    RatingViewModel(RatingRepository(dao))
                }
            }
    }
}
