package com.trenrepo.domain.usecase

import com.trenrepo.domain.common.Either
import com.trenrepo.domain.entity.Repo
import com.trenrepo.domain.repository.GithubRepository
import com.trenrepo.domain.requestbody.GithubRequestBody
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTrendingReposUseCase @Inject constructor(
    private val repository: GithubRepository
) : UseCase<Repo, GithubRequestBody> {
    override fun execute(params: GithubRequestBody): Flow<Either<Repo>> {
        return repository.getTrendingRepositories(
            query = params.query,
            sort = params.sort,
            order = params.order,
            perPage = params.perPage
        )
    }
}