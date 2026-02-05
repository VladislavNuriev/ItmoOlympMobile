package com.example.network.dto

import com.google.gson.annotations.SerializedName


data class AwayTeam (

    @SerializedName("id") val id : Int,
    @SerializedName("name") val name : String,
    @SerializedName("flashId") val flashId : String,
    @SerializedName("country") val country : Country
)