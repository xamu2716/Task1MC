package com.example.task1mc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.task1mc.navigation.AppNavigation
import com.example.task1mc.ui.theme.Task1MCTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Task1MCTheme {
                AppNavigation()
            }
        }
    }
}