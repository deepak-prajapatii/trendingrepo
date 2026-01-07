package com.trendrepo.data.repository

import com.trenrepo.domain.common.Either
import com.trenrepo.domain.common.GlobalException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException


abstract class BaseRepository {

    protected suspend fun <T> safeApiCall(
        apiCall: suspend () -> Response<T>
    ): Either<T> {
        return try {
            val response = apiCall()

            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) {
                    Either.success(body)
                } else {
                    Either.failure(
                        GlobalException(
                            errorMessage = "Empty response from server"
                        )
                    )
                }
            } else {
                Either.failure(
                    GlobalException(
                        code = response.code(),
                        errorMessage = response.message().ifBlank {
                            "HTTP ${response.code()} error"
                        }
                    )
                )
            }

        } catch (e: IOException) {
            Either.failure(
                GlobalException(
                    errorMessage = "Network error, please try again",
                    cause = e
                )
            )
        } catch (e: SocketTimeoutException) {
            Either.failure(
                GlobalException(
                    errorMessage = "Request timed out, please try again",
                    cause = e
                )
            )
        } catch (e: Exception) {
            Either.failure(
                GlobalException(
                    errorMessage = e.message ?: "Something went wrong",
                    cause = e
                )
            )
        }
    }
}
