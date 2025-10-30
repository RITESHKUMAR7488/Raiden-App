package com.example.raidenapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.raidenapp.navigation.AppNavigation
import com.example.raidenapp.ui.theme.RidanAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RidanAppTheme {
                AppNavigation()
            }
        }
    }
}