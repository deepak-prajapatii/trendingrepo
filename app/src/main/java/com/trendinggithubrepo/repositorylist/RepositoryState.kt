package com.trendinggithubrepo.repositorylist

import com.trendinggithubrepo.common.UIState
import com.trenrepo.domain.entity.Repo
import com.trenrepo.domain.entity.RepoDetails

data class RepositoryState(
    val isLoading: Boolean = false,
    val repos: List<RepoDetails> = emptyList()
): UIState