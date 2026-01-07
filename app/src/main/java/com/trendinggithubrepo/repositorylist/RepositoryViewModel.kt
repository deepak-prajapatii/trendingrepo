package com.trendinggithubrepo.repositorylist

import androidx.lifecycle.viewModelScope
import com.trendinggithubrepo.common.BaseViewModel
import com.trenrepo.domain.requestbody.GithubRequestBody
import com.trenrepo.domain.usecase.GetTrendingReposUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RepositoryViewModel @Inject constructor(
    private val getTrendingReposUseCase: GetTrendingReposUseCase
) : BaseViewModel<RepositoryState, RepositoryEvent>(initialSTATE = RepositoryState()) {


    private val queryFlow = MutableStateFlow("")

    init {
        observeSearchQuery()
    }

    fun onSearchQueryChange(query: String) {
        updateState {
            it.copy(
                query = query,
                hasSearched = query.isNotBlank()
            )
        }

        queryFlow.value = query
    }

    @OptIn(FlowPreview::class)
    private fun observeSearchQuery() {
        viewModelScope.launch {
            queryFlow
                .debounce(SEARCH_DEBOUNCE_MILLIS)
                .map { it.trim() }
                .distinctUntilChanged()
                .filter { it.length >=  MIN_SEARCH_CHAR_LENGTH }
                .collectLatest { query ->
                    getRepositories(query)
                }
        }
    }

    private fun getRepositories(query: String) {
        val reqBody = GithubRequestBody(
            query = query,
            order = "desc",
            sort = "stars",
            perPage = 30
        )

        viewModelScope.launch {
            updateState { it.copy(isLoading = true) }

            try {
                getTrendingReposUseCase.execute(reqBody)
                    .collectLatest { either ->
                        either
                            .onSuccess { repos ->
                                updateState {
                                    it.copy(repos = repos.items)
                                }
                            }
                            .onFailure {
                            }
                    }
            } finally {
                updateState { it.copy(isLoading = false) }
            }
        }
    }


    companion object {
        private const val MIN_SEARCH_CHAR_LENGTH = 3
        private const val SEARCH_DEBOUNCE_MILLIS = 300L
    }
}