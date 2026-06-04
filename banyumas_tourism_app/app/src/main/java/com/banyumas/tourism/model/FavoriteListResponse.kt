package com.banyumas.tourism.model

data class FavoriteListResponse(
    val success: Boolean,
    val data: List<FavoriteResponse>
)