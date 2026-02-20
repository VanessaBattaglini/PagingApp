package com.example.compaginationapp.data

import com.example.compaginationapp.data.Response.ResponseWrapper
import retrofit2.http.GET
import retrofit2.http.Query

interface RickMortyApiService {

    @GET("/api/character")
    suspend fun getCharacters(@Query("page") page:Int): ResponseWrapper
}