package com.trendrepo.data.remote.mappers

import com.trendrepo.data.remote.responsebody.OwnerDto
import com.trenrepo.domain.entity.Owner
import kotlin.math.log

fun OwnerDto.toDomain(): Owner {
    return Owner(
        login = login,
        avatarUrl = avatarUrl
    )
}