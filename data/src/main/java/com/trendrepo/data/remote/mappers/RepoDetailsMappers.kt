package com.trendrepo.data.remote.mappers

import com.trendrepo.data.remote.responsebody.RepoDetailsDto
import com.trenrepo.domain.entity.RepoDetails

fun RepoDetailsDto.toDomain(): RepoDetails {
    return RepoDetails(
        id = id,
        name = name,
        fullName = fullName,
        owner = owner.toDomain(),
        htmlUrl = htmlUrl,
        description = description,
        stargazersCount = stargazersCount,
        forksCount = forksCount,
        watchersCount = watchersCount,
        language = language,
        createdAt = createdAt
    )
}