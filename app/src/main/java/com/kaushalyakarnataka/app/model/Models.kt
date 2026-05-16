package com.kaushalyakarnataka.app.model

import com.google.firebase.Timestamp

data class AppUser(
    val uid: String = "",
    val fullName: String = "",
    val phone: String = "",
    val email: String = "",
    val role: String = "customer",
    val primaryCategory: String = "",
    val profileImageUrl: String = "",
    val bio: String = "",
    val location: String = "",
    val yearsOfExperience: Long = 0,
    val portfolioImages: List<String> = emptyList(),
    val averageRating: Double = 0.0,
    val totalRatings: Long = 0,
    val profileSetupComplete: Boolean = false,
    val createdAt: Timestamp? = null
)

data class ServiceCard(
    val id: String = "",
    val workerId: String = "",
    val workerName: String = "",
    val workerPhone: String = "",
    val workerProfileImage: String = "",
    val title: String = "",
    val description: String = "",
    val category: String = "",
    val price: Long = 0,
    val imageUrl: String = "",
    val averageRating: Double = 0.0,
    val createdAt: Timestamp? = null,
    val updatedAt: Timestamp? = null
)

data class Review(
    val id: String = "",
    val workerId: String = "",
    val customerId: String = "",
    val customerName: String = "",
    val rating: Long = 0,
    val comment: String = "",
    val createdAt: Timestamp? = null
)

data class AppNotification(
    val id: String = "",
    val type: String = "",
    val fromUserId: String = "",
    val fromUserName: String = "",
    val toUserId: String = "",
    val message: String = "",
    val isRead: Boolean = false,
    val createdAt: Timestamp? = null
)
