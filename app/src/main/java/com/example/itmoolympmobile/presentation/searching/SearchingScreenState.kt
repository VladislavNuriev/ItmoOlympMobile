package com.example.itmoolympmobile.presentation.searching

import com.example.itmoolympmobile.domain.FootballMatch

data class SearchingScreenState(
    val league: String = "",
    val query: String = "",
    val matches: List<FootballMatch> = emptyList(),
    val isLoading: Boolean = false,
)

