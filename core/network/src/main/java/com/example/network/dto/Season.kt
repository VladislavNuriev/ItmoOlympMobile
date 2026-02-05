package com.example.network.dto

import com.google.gson.annotations.SerializedName

data class Season (
    @SerializedName("uid") val uid : String,
    @SerializedName("year") val year : Int,
    @SerializedName("league") val league : League
)