package com.example.fitnessapp.model

import androidx.annotation.DrawableRes

data class FitnessDay(
    val day: Int,
    val title: String,
    val shortDescription: String,
    val fullDescription: String,
    @param:DrawableRes val imageRes: Int
)