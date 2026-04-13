package com.example.pathocare

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.pathocare.ui.navigation.PathoCareApp
import com.example.pathocare.ui.theme.PathoCareTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PathoCareTheme {
                PathoCareApp()
            }
        }
    }
}