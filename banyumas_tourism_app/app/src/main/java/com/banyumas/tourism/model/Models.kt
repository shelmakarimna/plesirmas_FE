package com.banyumas.tourism.model

data class Wisata(
    val id: Int,
    val name: String,
    val category: String,
    val description: String,
    val location: String,
    val ticketPrice: Int,
    val rating: Float,
    val imageUrl: String,
    val galleryImages: List<String> = emptyList(),
    val facilities: List<String> = emptyList(),
    val latitude: Double,
    val longitude: Double
)

data class Category(
    val id: Int,
    val name: String,
    val icon: String
)

data class Promo(
    val id: Int,
    val title: String,
    val subtitle: String,
    val imageUrl: String,
    val discount: String
)

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val photoUrl: String? = null
)