package com.trenrepo.domain.usecase

import com.trenrepo.domain.common.Either
import kotlinx.coroutines.flow.Flow

interface UseCase<out ReturnType, in Params> {
    fun execute(params: Params): Flow<Either<ReturnType>>
}