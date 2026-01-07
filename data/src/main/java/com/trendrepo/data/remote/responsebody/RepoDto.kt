package com.trendrepo.data.remote.responsebody

import com.google.gson.annotations.SerializedName

data class RepoDto(
    @SerializedName("total_count")
    val totalCount: Int,
    @SerializedName("incomplete_results")
    val incompleteResults: Boolean,
    val items: List<RepoDetailsDto>
)