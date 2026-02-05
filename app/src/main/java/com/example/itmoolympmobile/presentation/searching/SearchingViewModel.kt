package com.example.itmoolympmobile.presentation.searching

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.itmoolympmobile.presentation.upcuming.UpcomingScreenState
import com.example.network.ApiService
import com.example.network.dto.League
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class SearchingViewModel @Inject constructor(
    val apiService: ApiService
) : ViewModel() {
    private val _state = MutableStateFlow(SearchingScreenState())
    val state: StateFlow<SearchingScreenState> = _state.asStateFlow()

    private val query = MutableStateFlow("")

    private lateinit var leagues: List<League>

//    init {
//        loadLeague()
//        query
//            .onEach { input ->
//                _state.update { it.copy(query = input) }
//            }
//            .flatMapLatest { input ->
//                if (input.isNotBlank()) {
//                    leagues.filter { league ->
//                        league.name.contains(input)
//                    }
//                }
//            }
//            .onEach { leagues ->
//                _state.update { it.copy(leagues = leagues) }
//            }.launchIn(viewModelScope)
//    }

    private fun loadLeague() {
        viewModelScope.launch(Dispatchers.IO) {
            val response = apiService.getLeagueList()
            leagues = response.data
        }
    }
}