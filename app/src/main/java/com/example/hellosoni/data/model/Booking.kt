package com.yourdomain.tractorrentalapp.data.model // Adjust package name

import com.google.firebase.Timestamp

data class Booking(
    val id: String = "", // Document ID from Firestore
    val tractorId: String = "",
    val tractorName: String = "", // Denormalized
    val tractorImageUrl: String? = null, // Denormalized (first image)
    val ownerId: String = "",
    val renterId: String = "",
    val renterName: String = "", // Denormalized
    val renterPhoneNumber: String = "", // Denormalized
    val startDate: Timestamp = Timestamp.now(),
    val endDate: Timestamp = Timestamp.now(),
    val calculatedPrice: Double = 0.0,
    val status: String = BookingStatus.PENDING.name,
    val noteFromRenter: String? = null,
    val requestedAt: Timestamp = Timestamp.now(),
    val lastUpdatedAt: Timestamp = Timestamp.now(),
    val chatId: String? = null // To link to a chat session once confirmed
)

enum class BookingStatus {
    PENDING,
    CONFIRMED,
    DECLINED_BY_OWNER,
    CANCELLED_BY_RENTER,
    COMPLETED,
    IN_PROGRESS // If you want to track active rentals
}
    