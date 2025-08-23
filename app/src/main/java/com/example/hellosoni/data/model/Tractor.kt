package com.yourdomain.tractorrentalapp.data.model // Adjust package name

import com.google.firebase.Timestamp

data class Tractor(
    val id: String = "", // Document ID from Firestore
    val ownerId: String = "", // UID of the User who owns this tractor
    val ownerName: String = "", // Denormalized for easier display
    val ownerPhoneNumber: String = "", // Denormalized, for contact post-booking
    val tractorName: String = "",
    val model: String? = null,
    val horsepower: Int = 0,
    val attachments: List<String> = emptyList(), // e.g., ["Plow", "Trailer"]
    val description: String? = null,
    val imageUrls: List<String> = emptyList(), // URLs from Cloud Storage
    val pricePerHour: Double = 0.0,
    val pricePerDay: Double? = null, // Optional
    val locationVillage: String = "",
    val locationDistrict: String? = null, // Optional
    val isListed: Boolean = true, // To temporarily hide a listing
    val createdAt: Timestamp = Timestamp.now(),
    val updatedAt: Timestamp = Timestamp.now()
)