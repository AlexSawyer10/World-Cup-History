package com.example.worldcupinfo.navigation

sealed class Screen(val route: String) {
    data object Welcome : Screen("welcome")
    data object Search : Screen("search")
    data object Result : Screen("result/{year}") {
        fun createRoute(year: String) = "result/$year"
    }
}
