
package com.example.firebasechat.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.firebasechat.MainViewModel

@Composable
fun MessageScreen(viewModel: MainViewModel, onSignOut: () -> Unit) {

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text("Останнє повідомлення:")
        Text(viewModel.message)

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = viewModel.input,
            onValueChange = { viewModel.input = it },
            label = { Text("Введіть повідомлення") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { viewModel.sendMessage() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Відправити")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.logout()
                onSignOut()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sign out")
        }

        viewModel.error?.let {
            Text("Помилка: $it")
        }
    }
}
