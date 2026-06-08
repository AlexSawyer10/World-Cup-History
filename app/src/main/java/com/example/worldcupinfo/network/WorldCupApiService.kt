package com.example.worldcupinfo.network

import com.example.worldcupinfo.data.WorldCupResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface WorldCupApiService {
    @GET("{year}/worldcup.json")
    suspend fun getWorldCup(@Path("year") year: String): WorldCupResponse
}
