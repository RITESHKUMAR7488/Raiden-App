package com.example.raidenapp.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush

// Main Theme Colors
val DarkBackground = Color(0xFF0A0A0A)
val CardDark = Color(0xFF1E1E1E)
val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFFB0B0B0)

// Vibrant Accent Colors
val VibrantPurple = Color(0xFF6200EE)
val VibrantBlue = Color(0xFF3700B3)
val GoldStar = Color(0xFFFFD700)

// Gradient
val PrimaryGradient = Brush.horizontalGradient(
    colors = listOf(VibrantPurple, VibrantBlue)
)

// Specific UI elements
val SelectedBorder = VibrantPurple
val UnselectedBorder = Color(0xFF3A3A3A)
val SelectedPlanText = Color(0xFFFFFFFF)
val UnselectedPlanText = Color(0xFFB0B0B0)
val ButtonText = Color(0xFFFFFFFF)
val IconTint = Color(0xFF8A8A8A)