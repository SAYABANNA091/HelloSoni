package com.yourdomain.tractorrentalapp.core.constants // Adjust package name

object AppConstants {
    // Firestore Collections
    const val USERS_COLLECTION = "users"
    const val TRACTORS_COLLECTION = "tractors"
    const val BOOKINGS_COLLECTION = "bookings"
    const val CHATS_COLLECTION = "chats" // For later
    const val MESSAGES_SUBCOLLECTION = "messages" // For later

    // User Roles (already in User.kt, but could be here if widely used as strings)

    // Other app-wide constants
    const val OTP_TIMEOUT_SECONDS = 60L
}