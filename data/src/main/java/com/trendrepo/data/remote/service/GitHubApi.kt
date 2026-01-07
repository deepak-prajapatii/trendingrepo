package com.trendrepo.data.remote.service

import com.trendrepo.data.remote.responsebody.RepoDto
import retrofit2.http.GET
import retrofit2.http.Query

interface GitHubApi {
    @GET("search/repositories")
    suspend fun getTrendingRepositories(
        @Query("q") query: String,
        @Query("sort") sort: String = "stars",
        @Query("order") order: String,
        @Query("per_page") perPage: Int
    ): List<RepoDto>
}