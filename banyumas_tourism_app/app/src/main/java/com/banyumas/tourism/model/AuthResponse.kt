package com.banyumas.tourism.model

data class AuthResponse(
    val success: Boolean,
    val message: String,
    val user: User
)