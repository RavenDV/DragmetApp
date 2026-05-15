package com.dragmet.app.ui.login

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(onLogin: () -> Unit) {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text("Dragmet", style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(24.dp))

            Button(onClick = onLogin) {
                Text("Войти через Google")
            }

            Spacer(Modifier.height(12.dp))

            OutlinedButton(onClick = onLogin) {
                Text("Войти как гость")
            }
        }
    }
}