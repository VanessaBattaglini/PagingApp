package com.example.compaginationapp.presentation

import com.google.gson.annotations.SerializedName

data class RickMortyModel(
    val id: Int,
    val name: String,
    val isAlive: Boolean,
    val image: String
)
