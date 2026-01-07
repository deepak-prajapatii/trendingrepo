package com.trendrepo.data.repository

import com.trendrepo.data.remote.mappers.toDomain
import com.trendrepo.data.remote.responsebody.RepoDto
import com.trendrepo.data.remote.service.GitHubApi
import com.trenrepo.domain.common.Either
import com.trenrepo.domain.entity.Repo
import com.trenrepo.domain.repository.GithubRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GithubRepositoryImpl @Inject constructor(
    private val gitHubApi: GitHubApi
) : GithubRepository, BaseRepository() {

    override fun getTrendingRepositories(
        query: String, sort: String, order: String, perPage: Int
    ): Flow<Either<List<Repo>>> {
        return flow {
            val response = safeApiCall {
                gitHubApi.getTrendingRepositories(
                    query = query, sort = sort, order = order, perPage = perPage
                )
            }
            if (response is Either.Success) {
                emit(Either.success(response.data.toDomain()))
            } else if (response is Either.Failure) {
                emit(Either.failure(response.exception))
            }
        }
    }
}