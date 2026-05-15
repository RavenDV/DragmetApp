package com.dragmet.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import com.dragmet.app.ui.login.LoginScreen
import com.dragmet.app.ui.tabs.MainTabs

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var loggedIn by remember { mutableStateOf(false) }

            if (!loggedIn) {
                LoginScreen { loggedIn = true }
            } else {
                MainTabs()
            }
        }
    }
}