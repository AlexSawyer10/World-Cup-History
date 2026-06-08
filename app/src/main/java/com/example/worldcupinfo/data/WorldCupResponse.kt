package com.example.worldcupinfo.data

data class WorldCupResponse(
    val name: String,
    val matches: List<Match>
)

data class Match(
    val round: String?,
    val date: String?,
    val time: String?,
    val team1: String?,
    val team2: String?,
    val score: Score?,
    val group: String?,
    val ground: String?
)

data class Score(
    val ft: List<Int>?
)
