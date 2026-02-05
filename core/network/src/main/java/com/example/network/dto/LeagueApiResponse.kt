package com.example.network.dto

import com.google.gson.annotations.SerializedName


data class LeagueApiResponse (
    @SerializedName("status") val status : String,
    @SerializedName("data") val data : List<League>,
)