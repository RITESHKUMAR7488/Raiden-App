package com.example.raidenapp.data.repository

import com.example.raidenapp.data.MockData
import com.example.raidenapp.data.model.Partner
import com.example.raidenapp.data.model.Plan
import com.example.raidenapp.data.model.Testimonial
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

data class SocialProofData(
    val partners: List<Partner> = emptyList(),
    val testimonials: List<Testimonial> = emptyList()
)

data class PricingData(
    val plans: List<Plan> = emptyList()
)

class AppRepository {

    suspend fun getSocialProofData(): Result<SocialProofData> {
        return withContext(Dispatchers.IO) {
            try {
                delay(1500)
                val data = SocialProofData(
                    partners = MockData.partners,
                    testimonials = MockData.testimonials
                )
                Result.success(data)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun getPricingData(): Result<PricingData> {
        return withContext(Dispatchers.IO) {
            try {
                delay(1000)
                val data = PricingData(
                    plans = MockData.plans
                )
                Result.success(data)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}