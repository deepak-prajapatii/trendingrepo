package com.trenrepo.domain.common

data class GlobalException(
    val code: Int? = null,
    val errorMessage: String,
    override val cause: Throwable? = null,
    val details: Map<String, Any>? = null,
    val type: ErrorType = ErrorType.UNKNOWN
) : Exception(errorMessage, cause)