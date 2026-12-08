package com.filemanager.pro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var isUnlocked by remember { mutableStateOf(false) }
            
            if (isUnlocked) {
                DashboardScreen(
                    onLock = { isUnlocked = false }
                )
            } else {
                CalculatorScreen(
                    onUnlock = { isUnlocked = true }
                )
            }
        }
    }
}
