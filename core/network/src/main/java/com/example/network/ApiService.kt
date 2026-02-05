package com.example.network

import com.example.network.dto.FootballApiResponse
import com.example.network.dto.LeagueApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("Games/list")
    suspend fun getUpcomingMatches(
        @Query("key") key: String = ApiConfig.API_KEY,
        @Query("upcoming") isUpcoming: Boolean = true,
        @Query("from") fromDate: String,
        @Query("to") toDate: String
    ): FootballApiResponse

    @GET("Leagues")
    suspend fun getLeagueList(
        @Query("key") key: String = ApiConfig.API_KEY
    ): LeagueApiResponse
}