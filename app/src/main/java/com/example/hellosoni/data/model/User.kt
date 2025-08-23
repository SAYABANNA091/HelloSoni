package com.yourdomain.tractorrentalapp.data.model // Adjust package name if needed

import com.google.firebase.Timestamp // Import for server timestamp

data class User(
    val uid: String = "", // Firebase Auth UID
    val name: String = "",
    val phoneNumber: String = "",
    val village: String = "",
    val role: String = UserRole.RENTER.name, // Default role
    val fcmToken: String? = null, // For push notifications
    val profileImageUrl: String? = null,
    val createdAt: Timestamp = Timestamp.now() // For server-side timestamp
)

enum class UserRole {
    RENTER,
    OWNER,
    BOTH // If a user can be both
}

