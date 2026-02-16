
package com.example.firebasechat

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseUser

class MainViewModel : ViewModel() {

    private val repo = FirebaseRepository()

    var user by mutableStateOf(repo.currentUser())
    var message by mutableStateOf("")
    var input by mutableStateOf("")
    var error by mutableStateOf<String?>(null)

    init {
        repo.listenMessage(
            onChange = { message = it },
            onError = { error = it }
        )
    }

    fun sendMessage() {
        if (input.isBlank()) return

        repo.sendMessage(input) { success, err ->
            if (success) input = ""
            else error = err
        }
    }

    fun logout() {
        repo.signOut()
        user = null
    }

    fun setUser(firebaseUser: FirebaseUser?) {
        user = firebaseUser
    }
}
