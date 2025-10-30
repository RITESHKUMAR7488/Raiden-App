package com.example.raidenapp.data.model

data class Testimonial(
    val id: String,
    val quote: String,
    val user: User
)

data class User(
    val name: String,
    val role: String,
    val avatarUrl: String
)

data class Partner(
    val id: String,
    val name: String,
)

data class Plan(
    val id: String,
    val name: String,
    val period: String,
    val price: String,
    val features: List<PlanFeature>
)

data class PlanFeature(
    val description: String,
    val isIncluded: Boolean = true
)