package com.example.compaginationapp.data.Response

import com.google.gson.annotations.SerializedName

data class InfoResponse(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)



