package com.example.raidenapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.raidenapp.features.pricing.PricingScreen
import com.example.raidenapp.features.socialproof.SocialProofScreen

object AppRoutes {
    const val SOCIAL_PROOF = "social_proof"
    const val PRICIAVENG = "pricing"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.SOCIAL_PROOF
    ) {
        composable(AppRoutes.SOCIAL_PROOF) {
            SocialProofScreen(
                onNavigateToPricing = {
                    navController.navigate(AppRoutes.PRICIAVENG)
                }
            )
        }
        composable(AppRoutes.PRICIAVENG) {
            PricingScreen()
        }
    }
}