package com.example.compaginationapp.data.Response

import com.example.compaginationapp.presentation.RickMortyModel
import com.google.gson.annotations.SerializedName

data class CharacterResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("status") val status: String,
    @SerializedName("image") val image: String
){
    fun toPresentation(): RickMortyModel{
    return RickMortyModel(
        id = id,
        name = name,
        image = image,
        isAlive = status == "Alive"
    )
    }
}

