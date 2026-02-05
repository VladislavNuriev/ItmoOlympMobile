package com.example.itmoolympmobile.presentation.upcuming

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.itmoolympmobile.domain.FootballMatch
import com.example.itmoolympmobile.util.TimeUtil
import com.example.network.ApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@HiltViewModel
class UpcomingViewModel @Inject constructor(
    val apiService: ApiService
) : ViewModel() {

    private val _state = MutableStateFlow(UpcomingScreenState())
    val state: StateFlow<UpcomingScreenState> = _state.asStateFlow()


    init {
        loadMatches()
    }


    @RequiresApi(Build.VERSION_CODES.O)
    private fun loadMatches() {
        viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(isLoading = true) }
            val result = apiService.getUpcomingMatches(
                fromDate = TimeUtil.date,
                toDate = TimeUtil.toDate
            )
            val matches = result.data.map {
                FootballMatch(
                    date = it.date,
                    homeTeam = it.homeTeam.name,
                    awayTeam = it.awayTeam.name,
                    league = it.season.league.name,
                    country = it.season.league.country.name
                )
            }
            _state.update { it.copy(matches = matches, isLoading = false) }
        }
    }
}
