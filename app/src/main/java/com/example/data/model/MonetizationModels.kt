package com.example.data.model

enum class SubscriptionTier(val label: String) {
    FREE("Free Tier"),
    PRO_MONTHLY("Pro Monthly"),
    PRO_ANNUAL("Pro Annual"),
    PRO_LIFETIME("Pro Lifetime")
}

data class SubscriptionPlan(
    val id: String,
    val title: String,
    val priceDisplay: String,
    val billingCycle: String,
    val badge: String? = null,
    val isBestValue: Boolean = false,
    val trialInfo: String? = null
)

data class ProFeatureItem(
    val title: String,
    val description: String,
    val tag: String
)

object MonetizationDefaults {
    val plans = listOf(
        SubscriptionPlan(
            id = "pro_lifetime",
            title = "Lifetime Pass",
            priceDisplay = "$4.99",
            billingCycle = "Pay once, keep forever",
            badge = "★ BEST VALUE • 70% OFF",
            isBestValue = true,
            trialInfo = "No recurring charges"
        ),
        SubscriptionPlan(
            id = "pro_annual",
            title = "Annual Pass",
            priceDisplay = "$9.99 / year",
            billingCycle = "Just $0.83 / month",
            badge = "7-DAY FREE TRIAL",
            isBestValue = false,
            trialInfo = "Free for 7 days, then $9.99/yr"
        ),
        SubscriptionPlan(
            id = "pro_monthly",
            title = "Monthly Pass",
            priceDisplay = "$1.99 / month",
            billingCycle = "Billed monthly",
            badge = null,
            isBestValue = false,
            trialInfo = "Cancel anytime"
        )
    )

    val proFeatures = listOf(
        ProFeatureItem(
            title = "All 100+ Tricky Cities",
            description = "Master Worcester, Spokane, Kissimmee, Puyallup, Sequim, Natchitoches, and every quirky US town.",
            tag = "Geography"
        ),
        ProFeatureItem(
            title = "Full Audio Quiz Master Bank",
            description = "Unlimited listening tests, streak challenges, and detailed pronunciation scorecards.",
            tag = "Practice"
        ),
        ProFeatureItem(
            title = "Super-Slow 0.4x Syllable Trainer",
            description = "Micro-level audio dissection to isolate difficult consonants, glottal stops, and vowel shifts.",
            tag = "Audio"
        ),
        ProFeatureItem(
            title = "Full 3D Flip Flashcard Deck",
            description = "All states, capitals, and cities with spaced repetition and mastery tracking.",
            tag = "Study"
        ),
        ProFeatureItem(
            title = "Unlimited Custom Pronounce Tool",
            description = "Type any town, parish, or township in America with precision pitch and tempo sliders.",
            tag = "Tool"
        ),
        ProFeatureItem(
            title = "100% Ad-Free & Offline Ready",
            description = "Completely distraction-free, privacy-first, and compliant with all educational standards.",
            tag = "Clean UX"
        )
    )
}
