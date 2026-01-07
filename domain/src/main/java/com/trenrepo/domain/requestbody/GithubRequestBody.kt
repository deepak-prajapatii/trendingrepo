package com.trenrepo.domain.requestbody

data class GithubRequestBody(
    val query: String,
    val order: String,
    val sort: String,
    val perPage: Int
)