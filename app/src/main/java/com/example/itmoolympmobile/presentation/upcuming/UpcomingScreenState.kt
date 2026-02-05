package com.example.itmoolympmobile.presentation.upcuming

import com.example.itmoolympmobile.domain.FootballMatch

data class UpcomingScreenState(
    val matches: List<FootballMatch> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)