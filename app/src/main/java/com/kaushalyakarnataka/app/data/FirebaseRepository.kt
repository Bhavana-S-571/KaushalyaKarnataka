package com.kaushalyakarnataka.app.data

import android.net.Uri
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.SetOptions
import com.google.firebase.storage.FirebaseStorage
import com.kaushalyakarnataka.app.model.AppNotification
import com.kaushalyakarnataka.app.model.AppUser
import com.kaushalyakarnataka.app.model.Review
import com.kaushalyakarnataka.app.model.ServiceCard
import kotlinx.coroutines.tasks.await

class FirebaseRepository(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val db: FirebaseFirestore = FirebaseFirestore.getInstance(),
    private val storage: FirebaseStorage = FirebaseStorage.getInstance()
) {
    val currentUid: String? get() = auth.currentUser?.uid

    suspend fun register(name: String, phone: String, email: String, password: String, role: String, category: String): AppUser {
        val result = auth.createUserWithEmailAndPassword(email, password).await()
        val uid = result.user?.uid ?: error("Could not create user")
        val data = hashMapOf(
            "uid" to uid,
            "fullName" to name,
            "phone" to phone,
            "email" to email,
            "role" to role,
            "primaryCategory" to if (role == "worker") category else "",
            "profileImageUrl" to "",
            "bio" to "",
            "location" to "",
            "yearsOfExperience" to 0,
            "portfolioImages" to emptyList<String>(),
            "averageRating" to 0.0,
            "totalRatings" to 0,
            "profileSetupComplete" to false,
            "createdAt" to FieldValue.serverTimestamp()
        )
        db.collection("users").document(uid).set(data).await()
        return getCurrentUser() ?: error("User profile was not saved")
    }

    suspend fun login(email: String, password: String): AppUser {
        auth.signInWithEmailAndPassword(email, password).await()
        return getCurrentUser() ?: error("Profile not found")
    }

    fun logout() = auth.signOut()

    suspend fun sendPasswordReset(email: String) {
        auth.sendPasswordResetEmail(email).await()
    }

    suspend fun getCurrentUser(): AppUser? {
        val uid = currentUid ?: return null
        return db.collection("users").document(uid).get().await().toObject(AppUser::class.java)
    }

    suspend fun getUser(uid: String): AppUser? = db.collection("users").document(uid).get().await().toObject(AppUser::class.java)

    suspend fun updateWorkerProfile(bio: String, location: String, experience: Long, profileImage: Uri?, portfolio: List<Uri>) {
        val uid = currentUid ?: error("Login required")
        val profileUrl = profileImage?.let { uploadImage("profile_images/$uid/profile.jpg", it) }
        val portfolioUrls = portfolio.mapIndexed { index, uri -> uploadImage("portfolio_images/$uid/${Timestamp.now().seconds}_$index.jpg", uri) }
        val update = mutableMapOf<String, Any>(
            "bio" to bio,
            "location" to location,
            "yearsOfExperience" to experience,
            "profileSetupComplete" to true
        )
        if (profileUrl != null) update["profileImageUrl"] = profileUrl
        if (portfolioUrls.isNotEmpty()) update["portfolioImages"] = portfolioUrls
        db.collection("users").document(uid).set(update, SetOptions.merge()).await()
    }

    suspend fun saveService(existingId: String?, title: String, description: String, category: String, price: Long, image: Uri?) {
        val uid = currentUid ?: error("Login required")
        val user = getCurrentUser() ?: error("User profile not found")
        val doc = if (existingId.isNullOrBlank()) db.collection("services").document() else db.collection("services").document(existingId)
        val imageUrl = image?.let { uploadImage("service_images/$uid/${doc.id}.jpg", it) }
        val data = mutableMapOf<String, Any>(
            "id" to doc.id,
            "workerId" to uid,
            "workerName" to user.fullName,
            "workerPhone" to user.phone,
            "workerProfileImage" to user.profileImageUrl,
            "title" to title,
            "description" to description,
            "category" to category,
            "price" to price,
            "averageRating" to user.averageRating,
            "updatedAt" to FieldValue.serverTimestamp()
        )
        if (existingId.isNullOrBlank()) data["createdAt"] = FieldValue.serverTimestamp()
        if (imageUrl != null) data["imageUrl"] = imageUrl
        doc.set(data, SetOptions.merge()).await()
    }

    suspend fun deleteService(serviceId: String) {
        db.collection("services").document(serviceId).delete().await()
    }

    suspend fun allWorkers(): List<AppUser> = db.collection("users")
        .whereEqualTo("role", "worker")
        .orderBy("averageRating", Query.Direction.DESCENDING)
        .get().await().toObjects(AppUser::class.java)

    suspend fun allServices(): List<ServiceCard> = db.collection("services")
        .orderBy("createdAt", Query.Direction.DESCENDING)
        .get().await().toObjects(ServiceCard::class.java)

    suspend fun workerServices(workerId: String): List<ServiceCard> = db.collection("services")
        .whereEqualTo("workerId", workerId)
        .get().await().toObjects(ServiceCard::class.java)

    suspend fun workerReviews(workerId: String): List<Review> = db.collection("reviews")
        .whereEqualTo("workerId", workerId)
        .get().await().toObjects(Review::class.java)

    suspend fun sendHireRequest(worker: AppUser) {
        val me = getCurrentUser() ?: error("Login required")
        val data = mapOf(
            "type" to "hire_request",
            "fromUserId" to me.uid,
            "fromUserName" to me.fullName,
            "toUserId" to worker.uid,
            "message" to "${me.fullName} wants to hire you. Phone: ${me.phone}",
            "isRead" to false,
            "createdAt" to FieldValue.serverTimestamp()
        )
        db.collection("notifications").add(data).await()
    }

    suspend fun submitReview(worker: AppUser, rating: Long, comment: String) {
        val me = getCurrentUser() ?: error("Login required")
        val review = mapOf(
            "workerId" to worker.uid,
            "customerId" to me.uid,
            "customerName" to me.fullName,
            "rating" to rating,
            "comment" to comment,
            "createdAt" to FieldValue.serverTimestamp()
        )
        db.collection("reviews").add(review).await()
        recalculateRating(worker.uid)
        db.collection("notifications").add(mapOf(
            "type" to "new_review",
            "fromUserId" to me.uid,
            "fromUserName" to me.fullName,
            "toUserId" to worker.uid,
            "message" to "${me.fullName} gave you a $rating-star review",
            "isRead" to false,
            "createdAt" to FieldValue.serverTimestamp()
        )).await()
    }

    suspend fun notifications(): List<AppNotification> {
        val uid = currentUid ?: return emptyList()
        return db.collection("notifications").whereEqualTo("toUserId", uid).get().await().documents.mapNotNull { doc ->
            doc.toObject(AppNotification::class.java)?.copy(id = doc.id)
        }
    }

    suspend fun markNotificationRead(id: String) {
        db.collection("notifications").document(id).set(mapOf("isRead" to true), SetOptions.merge()).await()
    }

    private suspend fun recalculateRating(workerId: String) {
        val reviews = workerReviews(workerId)
        val total = reviews.size
        val average = if (total == 0) 0.0 else reviews.sumOf { it.rating }.toDouble() / total
        db.collection("users").document(workerId).set(mapOf("averageRating" to average, "totalRatings" to total), SetOptions.merge()).await()
        db.collection("services").whereEqualTo("workerId", workerId).get().await().documents.forEach { doc ->
            doc.reference.set(mapOf("averageRating" to average), SetOptions.merge()).await()
        }
    }

    private suspend fun uploadImage(path: String, uri: Uri): String {
        val ref = storage.reference.child(path)
        ref.putFile(uri).await()
        return ref.downloadUrl.await().toString()
    }
}

