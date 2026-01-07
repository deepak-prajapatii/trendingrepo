package com.trendinggithubrepo.navgraph

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.trendinggithubrepo.repositorylist.RepositoryScreen
import com.trendinggithubrepo.screens.Screen
import com.trendinggithubrepo.ui.theme.Surface


private const val mainRoute = "main-route"

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    Surface(modifier = Modifier.fillMaxSize()) {
        NavHost(
            route = mainRoute,
            navController = navController,
            startDestination = Screen.TrendingRepos.route,
        ) {
            composable(Screen.TrendingRepos.route) {
                RepositoryScreen()
            }
        }
    }
}