package com.trendinggithubrepo.screens

sealed class Screen(val name: String, val route: String) {
    object TrendingRepos : Screen(
        name = "Trending Repositories",
        route = "trending_repos"
    )
}