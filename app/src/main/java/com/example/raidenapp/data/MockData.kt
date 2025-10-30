package com.example.raidenapp.data

import com.example.raidenapp.data.model.*

object MockData {

    val partners = listOf(
        Partner(id = "1", name = "MIT"),
        Partner(id = "2", name = "IITB"),
        Partner(id = "3", name = "CMU"),
        Partner(id = "4", name = "Stanford"),
        Partner(id = "5", name = "Harvard"),
        Partner(id = "6", name = "Y Combinator")
    )

    val testimonials = listOf(
        Testimonial(
            id = "t1",
            quote = "This app helped me reduce my screen time drastically. I no longer feel trapped by endless scrolling on social media.",
            user = User(
                name = "Alice Johnson",
                role = "Content Writer",
                avatarUrl = "https://images.unsplash.com/photo-1508214751196-bcfd4ca60f91?q=80&w=200"
            )
        ),
        Testimonial(
            id = "t2",
            quote = "I used to waste hours daily on adult content. Thanks to this app, I finally broke free from that cycle and feel more productive.",
            user = User(
                name = "Michael Smith",
                role = "Software Engineer",
                avatarUrl = "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?q=80&w=200"
            )
        ),
        Testimonial(
            id = "t3",
            quote = "The app gave me the structure and motivation I needed to overcome my browsing addiction. Highly recommend it!",
            user = User(
                name = "Sarah Chen",
                role = "UX Designer",
                avatarUrl = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?q=80&w=200"
            )
        )
    )

    val plans = listOf(
        Plan(
            id = "free",
            name = "FREE",
            period = "3 months free",
            price = "Loading...",
            features = listOf(
                PlanFeature("Use app for 3 months free"),
                PlanFeature("Basic app and website blocking"),
                PlanFeature("Limited lock options"),
                PlanFeature("Single device usage only"),
                PlanFeature("Standard focus scheduling"),
                PlanFeature("Community support only", isIncluded = false),
                PlanFeature("Basic usage analytics", isIncluded = false)
            )
        ),
        Plan(
            id = "monthly",
            name = "MONTHLY",
            period = "per month",
            price = "$5.99",
            features = listOf(
                PlanFeature("Everything in Free, plus:"),
                PlanFeature("Advanced app/website blocking"),
                PlanFeature("Unlimited lock options"),
                PlanFeature("Multi-device sync"),
                PlanFeature("Priority support"),
                PlanFeature("Detailed usage analytics")
            )
        ),
        Plan(
            id = "annual",
            name = "ANNUAL",
            period = "per month",
            price = "$3.99",
            features = listOf(
                PlanFeature("Everything in Monthly, plus:"),
                PlanFeature("Billed as $47.99 once a year"),
                PlanFeature("Save 33%"),
                PlanFeature("Early access to new features"),
                PlanFeature("Custom focus modes")
            )
        )
    )
}