package com.trendinggithubrepo.repositorylist

import androidx.lifecycle.viewModelScope
import com.trendinggithubrepo.common.BaseViewModel
import com.trenrepo.domain.requestbody.GithubRequestBody
import com.trenrepo.domain.usecase.GetTrendingReposUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RepositoryViewModel @Inject constructor(
    private val getTrendingReposUseCase: GetTrendingReposUseCase
) : BaseViewModel<RepositoryState, RepositoryEvent>(initialSTATE = RepositoryState()) {

    fun getRepositories() {
        val reqBody = GithubRequestBody("", "", "", 30)
        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }
            getTrendingReposUseCase.execute(reqBody).collect { either ->
                    either.onSuccess { repos ->
                        updateState {
                            it.copy(
                                isLoading = false, repos = repos.items
                            )
                        }
                    }.onFailure {
                        // handle exceptions later
                        updateState { it.copy(isLoading = false) }
                    }
                }
        }
    }
}