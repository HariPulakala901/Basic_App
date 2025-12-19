package com.example.project_a.Project_a

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import com.google.firebase.storage.FirebaseStorage

class ProfileViewModel : ViewModel() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance()

    val uid = auth.currentUser?.uid ?: ""

    fun uploadProfileImage(uri: Uri, onComplete: (String?) -> Unit) {

        val storageRef = storage.reference.child("profileImages/$uid.jpg")

        storageRef.putFile(uri)
            .addOnSuccessListener {
                storageRef.downloadUrl.addOnSuccessListener { downloadUrl ->
                    saveImageUrl(downloadUrl.toString())
                    onComplete(downloadUrl.toString())
                }
            }
            .addOnFailureListener {
                onComplete(null)
            }
    }

    private fun saveImageUrl(url: String) {
        val data = mapOf("profileImageUrl" to url)

        db.collection("users").document(uid)
            .set(data, SetOptions.merge())
            .addOnSuccessListener {
                Log.d("PROFILE", "Image URL saved")
            }
            .addOnFailureListener { e ->
                Log.e("PROFILE", "Failed to save URL: ${e.message}")
            }
    }


    fun getProfileImage(onComplete: (String?) -> Unit) {
        db.collection("users").document(uid)
            .get()
            .addOnSuccessListener {
                onComplete(it.getString("profileImageUrl"))
            }
            .addOnFailureListener {
                onComplete(null)
            }
    }
}
