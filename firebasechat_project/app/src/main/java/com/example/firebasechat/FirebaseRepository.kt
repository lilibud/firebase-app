
package com.example.firebasechat

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseRepository {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    fun currentUser() = auth.currentUser

    fun signOut() = auth.signOut()

    fun sendMessage(text: String, onResult: (Boolean, String?) -> Unit) {
        val data = hashMapOf(
            "message" to text,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("messages")
            .document("latest")
            .set(data)
            .addOnSuccessListener { onResult(true, null) }
            .addOnFailureListener { onResult(false, it.message) }
    }

    fun listenMessage(onChange: (String) -> Unit, onError: (String) -> Unit) {
        db.collection("messages")
            .document("latest")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    onError(error.message ?: "Помилка")
                    return@addSnapshotListener
                }
                val msg = snapshot?.getString("message") ?: ""
                onChange(msg)
            }
    }
}
