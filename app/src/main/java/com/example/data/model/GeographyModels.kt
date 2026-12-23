package com.example.data.model

enum class USRegion(val displayName: String) {
    ALL("All Regions"),
    NORTHEAST("Northeast"),
    MIDWEST("Midwest"),
    SOUTH("South"),
    WEST("West"),
    TRICKY("Tricky Picks")
}

enum class PracticeFilter(val label: String) {
    ALL("All"),
    STATES("States"),
    CAPITALS("Capitals"),
    TRICKY("Tricky Cities"),
    SAVED("Saved ★")
}

data class CityItem(
    val name: String,
    val stateCode: String,
    val stateName: String,
    val phonetic: String,
    val ipa: String,
    val syllables: List<String>,
    val stressIndex: Int = 0,
    val pronunciationTip: String = "",
    val isCapital: Boolean = false,
    val isTricky: Boolean = false,
    val commonMispronunciation: String? = null,
    val audioText: String = "$name, $stateName"
)

data class USState(
    val id: String,
    val name: String,
    val capital: CityItem,
    val phonetic: String,
    val ipa: String,
    val syllables: List<String>,
    val stressIndex: Int = 0,
    val nickname: String,
    val region: USRegion,
    val postalCode: String,
    val yearAdmitted: Int,
    val funFact: String,
    val pronunciationTips: String,
    val famousCities: List<CityItem> = emptyList()
)

data class QuizQuestion(
    val id: String,
    val category: String, // "Listen & Identify", "Capital Match", "Tricky Pronunciation"
    val prompt: String,
    val spokenText: String,
    val options: List<String>,
    val correctIndex: Int,
    val phoneticGuide: String,
    val explanation: String
)

data class FlashcardItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val phonetic: String,
    val ipa: String,
    val syllables: List<String>,
    val stressIndex: Int,
    val audioText: String,
    val tip: String,
    val commonMispronunciation: String? = null,
    val isMastered: Boolean = false
)
