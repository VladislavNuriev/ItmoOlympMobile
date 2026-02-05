package com.example.network.dto

import com.google.gson.annotations.SerializedName

data class FootballApiResponse (
    @SerializedName("status") val status : String,
    @SerializedName("count") val count : Int,
    @SerializedName("data") val data : List<FootballMatchData>,
)