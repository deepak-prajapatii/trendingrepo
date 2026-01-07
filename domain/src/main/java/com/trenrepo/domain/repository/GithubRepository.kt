package com.trenrepo.domain.repository

import com.trenrepo.domain.common.Either
import com.trenrepo.domain.entity.Repo
import kotlinx.coroutines.flow.Flow

interface GithubRepository {
    fun getTrendingRepositories(
        query: String,
        sort: String,
        order: String,
        perPage: Int
    ): Flow<Either<List<Repo>>>
}