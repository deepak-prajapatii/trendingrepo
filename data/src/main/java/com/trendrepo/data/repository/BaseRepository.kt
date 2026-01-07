package com.trendrepo.data.repository

import com.trenrepo.domain.common.Either
import com.trenrepo.domain.common.GlobalException
import retrofit2.Response


abstract class BaseRepository {
    suspend fun <T> safeApiCall(
        call: suspend () -> Response<T>
    ): Either<T> {
        return try {
            val response = call()

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Either.success(body)
                } else {
                    Either.failure(GlobalException(errorMessage = ""))
                }
            } else {
                Either.failure(
                    GlobalException(errorMessage = "")
                )
            }

        } catch (e: Exception) {
            Either.failure(GlobalException(errorMessage = "", cause = e))
        }
    }
}