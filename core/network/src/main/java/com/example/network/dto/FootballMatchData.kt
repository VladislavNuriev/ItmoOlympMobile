package com.example.network.dto

import com.google.gson.annotations.SerializedName


data class FootballMatchData (

    @SerializedName("id") val id : Int,
    @SerializedName("flashId") val flashId : String,
    @SerializedName("date") val date : String,
    @SerializedName("homeTeam") val homeTeam : HomeTeam,
    @SerializedName("awayTeam") val awayTeam : AwayTeam,
    @SerializedName("season") val season : Season,
)