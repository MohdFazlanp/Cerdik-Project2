
package com.example.a193251_drnorizal_lab1

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.tasks.await

class CommunityRepository {

    private val db = FirebaseFirestore.getInstance()

    private val postsCollection =
        db.collection("community_posts")

    suspend fun addPost(post: CommunityPost) {

        // Authenticate user before publishing
        FirebaseManager.signInAnonymously()

        val document = postsCollection.document()

        val newPost = post.copy(
            id = document.id,
            createdAt = System.currentTimeMillis()
        )

        document.set(newPost).await()
    }

    suspend fun getPosts(): List<CommunityPost> {

        // Authenticate user before retrieving posts
        FirebaseManager.signInAnonymously()

        val snapshot = postsCollection
            .orderBy("createdAt", Query.Direction.DESCENDING)
            .get()
            .await()

        return snapshot.toObjects(CommunityPost::class.java)
    }
}
