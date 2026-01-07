package com.trendinggithubrepo.repositorylist

import com.trendinggithubrepo.common.UIEvent

sealed class RepositoryEvent: UIEvent {
    data class ShowError(val message: String) : RepositoryEvent()
}