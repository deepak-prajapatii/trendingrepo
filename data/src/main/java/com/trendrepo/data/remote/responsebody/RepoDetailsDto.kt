package com.trendrepo.data.remote.responsebody

import com.google.gson.annotations.SerializedName

data class RepoDetailsDto(
    val id: Long,
    val name: String,
    @SerializedName("full_name") val fullName: String,
    val owner: OwnerDto,
    @SerializedName("html_url") val htmlUrl: String,
    val description: String?,
    @SerializedName("stargazers_count") val stargazersCount: Int,
    @SerializedName("forks_count") val forksCount: Int,
    @SerializedName("watchers_count") val watchersCount: Int,
    val language: String?,
    @SerializedName("created_at") val createdAt: String
)