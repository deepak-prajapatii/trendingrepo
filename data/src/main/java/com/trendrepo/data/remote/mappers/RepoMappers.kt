package com.trendrepo.data.remote.mappers

import com.trendrepo.data.remote.responsebody.RepoDto
import com.trenrepo.domain.entity.Repo

fun RepoDto.toDomain(): Repo {
    return Repo(
        items = items.map { it.toDomain() }
    )
}

fun List<RepoDto>.toDomain(): List<Repo> {
    return map { it.toDomain() }
}