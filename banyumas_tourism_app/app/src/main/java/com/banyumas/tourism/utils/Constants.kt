package com.banyumas.tourism.utils

object AppConstants {
    // App Info
    const val APP_NAME = "Banyumas Tourism"
    const val APP_VERSION = "1.0.0"
    const val SUPPORT_EMAIL = "support@banyumastourism.id"

    // API/Network (untuk future backend integration)
    const val BASE_URL = "https://api.banyumastourism.id/"
    const val CONNECTION_TIMEOUT = 30L
    const val READ_TIMEOUT = 30L
    const val WRITE_TIMEOUT = 30L

    // Dummy Credentials
    const val DUMMY_EMAIL = "admin@gmail.com"
    const val DUMMY_PASSWORD = "123456"
    const val DUMMY_USER_NAME = "Aditya Dharmaawan"

    // Preferences Keys
    const val PREF_SESSION = "session"
    const val PREF_USER_EMAIL = "user_email"
    const val PREF_USER_NAME = "user_name"
    const val PREF_FAVORITES = "favorites"

    // Animation Durations
    const val ANIMATION_SHORT = 200L
    const val ANIMATION_MEDIUM = 500L
    const val ANIMATION_LONG = 1000L

    // Splash Screen
    const val SPLASH_DELAY = 2000L

    // Pagination (untuk future)
    const val PAGE_SIZE = 20
    const val INITIAL_PAGE = 1

    // Image Sizes
    const val THUMB_WIDTH = 300
    const val THUMB_HEIGHT = 300
    const val FULL_WIDTH = 600
    const val FULL_HEIGHT = 600

    // Search Debounce
    const val SEARCH_DEBOUNCE = 300L

    // Rating
    const val MIN_RATING = 1f
    const val MAX_RATING = 5f

    // Ticket Prices
    const val MIN_PRICE = 0
    const val MAX_PRICE = 500000
}

// Enum untuk kategori
enum class Category(val displayName: String, val emoji: String) {
    FOREST("Hutan", "🌲"),
    WATERFALL("Curug", "💧"),
    MOUNTAIN("Pegunungan", "⛰️"),
    HOT_SPRING("Pemandian Air Panas", "♨️"),
    CAMPING("Camping", "⛺"),
    PARK("Taman", "🌳"),
    FAMILY("Wisata Keluarga", "👨‍👩‍👧‍👦"),
    HISTORY("Sejarah", "📜"),
    RELIGION("Religi", "🕌"),
    FOOD("Kuliner", "🍜"),
    HIDDEN_GEM("Hidden Gem", "💎"),
    VILLAGE("Desa Wisata", "🏘️"),
    ADVENTURE("Petualangan", "🧗"),
    EDUCATION("Edukasi", "📚")
}

// HTTP Status Codes
object HttpStatus {
    const val SUCCESS = 200
    const val CREATED = 201
    const val BAD_REQUEST = 400
    const val UNAUTHORIZED = 401
    const val FORBIDDEN = 403
    const val NOT_FOUND = 404
    const val INTERNAL_ERROR = 500
}
