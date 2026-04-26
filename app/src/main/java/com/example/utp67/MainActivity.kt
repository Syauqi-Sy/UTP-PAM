package com.example.utp67

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.utp67.navigation.AppNavigation
import com.example.utp67.ui.theme.Utp67Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Utp67Theme {
                AppNavigation()
            }
        }
    }
}