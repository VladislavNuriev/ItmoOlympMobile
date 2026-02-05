package com.example.itmoolympmobile.domain

import com.example.network.dto.AwayTeam

data class FootballMatch(
    val date: String,
    val homeTeam: String,
    val awayTeam: String,
    val league: String,
    val country: String
)
