package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.USGeographyData
import com.example.data.UserProgressManager
import com.example.data.model.CityItem
import com.example.data.model.FlashcardItem
import com.example.data.model.PracticeFilter
import com.example.data.model.QuizQuestion
import com.example.data.model.USRegion
import com.example.data.model.USState
import com.example.util.PronunciationTtsEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

import com.example.data.PremiumManager
import com.example.data.model.SubscriptionPlan

enum class AppTab(val title: String) {
    EXPLORE("Explore"),
    TRICKY("Tricky Cities"),
    QUIZ("Quiz Practice"),
    FLASHCARDS("Flashcards"),
    CUSTOM("Pronounce Any")
}

data class FilteredGeoItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val phonetic: String,
    val ipa: String,
    val syllables: List<String>,
    val stressIndex: Int,
    val audioText: String,
    val badge: String,
    val isState: Boolean,
    val isCapital: Boolean,
    val isTricky: Boolean,
    val tip: String,
    val mispronunciation: String? = null,
    val stateReference: USState? = null,
    val cityReference: CityItem? = null
)

class PronunciationViewModel(application: Application) : AndroidViewModel(application) {

    val ttsEngine = PronunciationTtsEngine(application)
    val progressManager = UserProgressManager(application)
    val premiumManager = PremiumManager(application)

    private val _isPaywallVisible = MutableStateFlow(false)
    val isPaywallVisible: StateFlow<Boolean> = _isPaywallVisible.asStateFlow()

    private val _currentTab = MutableStateFlow(AppTab.EXPLORE)
    val currentTab: StateFlow<AppTab> = _currentTab.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedRegion = MutableStateFlow(USRegion.ALL)
    val selectedRegion: StateFlow<USRegion> = _selectedRegion.asStateFlow()

    private val _selectedFilter = MutableStateFlow(PracticeFilter.ALL)
    val selectedFilter: StateFlow<PracticeFilter> = _selectedFilter.asStateFlow()

    private val _selectedSpeechRate = MutableStateFlow(1.0f)
    val selectedSpeechRate: StateFlow<Float> = _selectedSpeechRate.asStateFlow()

    private val _detailState = MutableStateFlow<USState?>(null)
    val detailState: StateFlow<USState?> = _detailState.asStateFlow()

    private val _detailCity = MutableStateFlow<CityItem?>(null)
    val detailCity: StateFlow<CityItem?> = _detailCity.asStateFlow()

    // Quiz State
    private val _quizQuestions = MutableStateFlow(USGeographyData.quizQuestions)
    val quizQuestions: StateFlow<List<QuizQuestion>> = _quizQuestions.asStateFlow()

    private val _currentQuizIndex = MutableStateFlow(0)
    val currentQuizIndex: StateFlow<Int> = _currentQuizIndex.asStateFlow()

    private val _selectedQuizOption = MutableStateFlow<Int?>(null)
    val selectedQuizOption: StateFlow<Int?> = _selectedQuizOption.asStateFlow()

    private val _quizStreak = MutableStateFlow(0)
    val quizStreak: StateFlow<Int> = _quizStreak.asStateFlow()

    private val _isQuizCompleted = MutableStateFlow(false)
    val isQuizCompleted: StateFlow<Boolean> = _isQuizCompleted.asStateFlow()

    // Flashcards State
    private val _flashcards = MutableStateFlow(generateInitialFlashcards())
    val flashcards: StateFlow<List<FlashcardItem>> = _flashcards.asStateFlow()

    private val _currentCardIndex = MutableStateFlow(0)
    val currentCardIndex: StateFlow<Int> = _currentCardIndex.asStateFlow()

    private val _isCardFlipped = MutableStateFlow(false)
    val isCardFlipped: StateFlow<Boolean> = _isCardFlipped.asStateFlow()

    // Custom Pronouncer State
    private val _customCityInput = MutableStateFlow("")
    val customCityInput: StateFlow<String> = _customCityInput.asStateFlow()

    private val _customStateInput = MutableStateFlow("")
    val customStateInput: StateFlow<String> = _customStateInput.asStateFlow()

    private val _customSpeechRate = MutableStateFlow(0.85f)
    val customSpeechRate: StateFlow<Float> = _customSpeechRate.asStateFlow()

    private val _customPitch = MutableStateFlow(1.0f)
    val customPitch: StateFlow<Float> = _customPitch.asStateFlow()

    // Filtered Items State
    val filteredItems: StateFlow<List<FilteredGeoItem>> = combine(
        _searchQuery,
        _selectedRegion,
        _selectedFilter,
        progressManager.bookmarkedIds
    ) { query, region, filter, bookmarks ->
        computeFilteredItems(query.trim(), region, filter, bookmarks)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setTab(tab: AppTab) {
        _currentTab.value = tab
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedRegion(region: USRegion) {
        _selectedRegion.value = region
    }

    fun setSelectedFilter(filter: PracticeFilter) {
        _selectedFilter.value = filter
    }

    fun setSpeechRate(rate: Float) {
        _selectedSpeechRate.value = rate
    }

    fun openStateDetail(state: USState) {
        _detailState.value = state
    }

    fun closeStateDetail() {
        _detailState.value = null
    }

    fun openCityDetail(city: CityItem) {
        _detailCity.value = city
    }

    fun closeCityDetail() {
        _detailCity.value = null
    }

    fun playAudio(text: String, rateOverride: Float? = null) {
        val rate = rateOverride ?: _selectedSpeechRate.value
        ttsEngine.speak(text, speechRate = rate)
    }

    fun playSlowAudio(text: String) {
        ttsEngine.speak(text, speechRate = 0.55f)
    }

    fun toggleBookmark(id: String) {
        progressManager.toggleBookmark(id)
    }

    // Paywall & Monetization Functions
    fun openPaywall() {
        _isPaywallVisible.value = true
    }

    fun closePaywall() {
        _isPaywallVisible.value = false
    }

    fun purchasePlan(plan: SubscriptionPlan) {
        premiumManager.purchasePlan(plan)
        closePaywall()
    }

    fun restorePurchases() {
        premiumManager.restorePurchases()
    }

    // Quiz Functions
    fun selectQuizOption(index: Int) {
        if (_selectedQuizOption.value != null) return
        _selectedQuizOption.value = index
        val currentQuestion = _quizQuestions.value.getOrNull(_currentQuizIndex.value) ?: return
        val isCorrect = index == currentQuestion.correctIndex
        progressManager.recordQuizAnswer(isCorrect)
        if (isCorrect) {
            _quizStreak.value += 1
        } else {
            _quizStreak.value = 0
        }
    }

    fun nextQuizQuestion() {
        val next = _currentQuizIndex.value + 1
        if (next < _quizQuestions.value.size) {
            _currentQuizIndex.value = next
            _selectedQuizOption.value = null
            // Auto play the new question audio
            _quizQuestions.value.getOrNull(next)?.let {
                ttsEngine.speak(it.spokenText, speechRate = 0.9f)
            }
        } else {
            _isQuizCompleted.value = true
        }
    }

    fun restartQuiz() {
        _quizQuestions.value = USGeographyData.quizQuestions.shuffled()
        _currentQuizIndex.value = 0
        _selectedQuizOption.value = null
        _isQuizCompleted.value = false
        _quizStreak.value = 0
        _quizQuestions.value.firstOrNull()?.let {
            ttsEngine.speak(it.spokenText, speechRate = 0.9f)
        }
    }

    // Flashcard Functions
    fun flipCard() {
        _isCardFlipped.value = !_isCardFlipped.value
        if (_isCardFlipped.value) {
            val card = _flashcards.value.getOrNull(_currentCardIndex.value)
            card?.let { ttsEngine.speak(it.audioText, speechRate = 0.85f) }
        }
    }

    fun markCardMastered(isMastered: Boolean) {
        val card = _flashcards.value.getOrNull(_currentCardIndex.value) ?: return
        progressManager.markFlashcardMastered(card.id, isMastered)
        nextFlashcard()
    }

    fun nextFlashcard() {
        _isCardFlipped.value = false
        val next = (_currentCardIndex.value + 1) % _flashcards.value.size
        _currentCardIndex.value = next
    }

    fun prevFlashcard() {
        _isCardFlipped.value = false
        val prev = if (_currentCardIndex.value > 0) _currentCardIndex.value - 1 else _flashcards.value.size - 1
        _currentCardIndex.value = prev
    }

    // Custom Pronouncer Functions
    fun setCustomCity(city: String) {
        _customCityInput.value = city
    }

    fun setCustomState(state: String) {
        _customStateInput.value = state
    }

    fun setCustomSpeechRate(rate: Float) {
        _customSpeechRate.value = rate
    }

    fun setCustomPitch(pitch: Float) {
        _customPitch.value = pitch
    }

    fun playCustomAudio() {
        val city = _customCityInput.value.trim()
        val state = _customStateInput.value.trim()
        val textToSpeak = when {
            city.isNotEmpty() && state.isNotEmpty() -> "$city, $state"
            city.isNotEmpty() -> city
            state.isNotEmpty() -> state
            else -> "United States of America"
        }
        ttsEngine.speak(textToSpeak, speechRate = _customSpeechRate.value, pitch = _customPitch.value)
    }

    private fun computeFilteredItems(
        query: String,
        region: USRegion,
        filter: PracticeFilter,
        bookmarks: Set<String>
    ): List<FilteredGeoItem> {
        val items = mutableListOf<FilteredGeoItem>()

        // 1. Add States
        USGeographyData.states.forEach { state ->
            val matchesRegion = region == USRegion.ALL || state.region == region
            val matchesFilter = when (filter) {
                PracticeFilter.ALL -> true
                PracticeFilter.STATES -> true
                PracticeFilter.CAPITALS -> false
                PracticeFilter.TRICKY -> false
                PracticeFilter.SAVED -> bookmarks.contains("state_${state.id}")
            }

            val matchesQuery = query.isEmpty() ||
                state.name.contains(query, ignoreCase = true) ||
                state.postalCode.contains(query, ignoreCase = true) ||
                state.phonetic.contains(query, ignoreCase = true) ||
                state.capital.name.contains(query, ignoreCase = true)

            if (matchesRegion && matchesFilter && matchesQuery) {
                items.add(
                    FilteredGeoItem(
                        id = "state_${state.id}",
                        title = state.name,
                        subtitle = "Capital: ${state.capital.name} • ${state.nickname}",
                        phonetic = state.phonetic,
                        ipa = state.ipa,
                        syllables = state.syllables,
                        stressIndex = state.stressIndex,
                        audioText = state.name,
                        badge = state.postalCode,
                        isState = true,
                        isCapital = false,
                        isTricky = false,
                        tip = state.pronunciationTips,
                        mispronunciation = null,
                        stateReference = state
                    )
                )
            }

            // Capital City items if filter allows
            val matchesCapFilter = when (filter) {
                PracticeFilter.ALL -> true
                PracticeFilter.STATES -> false
                PracticeFilter.CAPITALS -> true
                PracticeFilter.TRICKY -> state.capital.isTricky
                PracticeFilter.SAVED -> bookmarks.contains("city_${state.capital.name}_${state.id}")
            }

            val capMatchesQuery = query.isEmpty() ||
                state.capital.name.contains(query, ignoreCase = true) ||
                state.name.contains(query, ignoreCase = true) ||
                state.capital.phonetic.contains(query, ignoreCase = true)

            if (matchesRegion && matchesCapFilter && capMatchesQuery) {
                items.add(
                    FilteredGeoItem(
                        id = "city_${state.capital.name}_${state.id}",
                        title = state.capital.name,
                        subtitle = "Capital of ${state.name}",
                        phonetic = state.capital.phonetic,
                        ipa = state.capital.ipa,
                        syllables = state.capital.syllables,
                        stressIndex = state.capital.stressIndex,
                        audioText = "${state.capital.name}, ${state.name}",
                        badge = "★ Capital",
                        isState = false,
                        isCapital = true,
                        isTricky = state.capital.isTricky,
                        tip = state.capital.pronunciationTip,
                        mispronunciation = state.capital.commonMispronunciation,
                        cityReference = state.capital
                    )
                )
            }

            // Famous Cities
            state.famousCities.forEach { city ->
                val cityMatchesFilter = when (filter) {
                    PracticeFilter.ALL -> true
                    PracticeFilter.STATES -> false
                    PracticeFilter.CAPITALS -> false
                    PracticeFilter.TRICKY -> city.isTricky
                    PracticeFilter.SAVED -> bookmarks.contains("city_${city.name}_${city.stateCode}")
                }
                val cityMatchesQuery = query.isEmpty() ||
                    city.name.contains(query, ignoreCase = true) ||
                    state.name.contains(query, ignoreCase = true) ||
                    city.phonetic.contains(query, ignoreCase = true)

                if (matchesRegion && cityMatchesFilter && cityMatchesQuery) {
                    items.add(
                        FilteredGeoItem(
                            id = "city_${city.name}_${city.stateCode}",
                            title = city.name,
                            subtitle = "City in ${state.name}",
                            phonetic = city.phonetic,
                            ipa = city.ipa,
                            syllables = city.syllables,
                            stressIndex = city.stressIndex,
                            audioText = "${city.name}, ${state.name}",
                            badge = if (city.isTricky) "Tricky" else city.stateCode,
                            isState = false,
                            isCapital = false,
                            isTricky = city.isTricky,
                            tip = city.pronunciationTip,
                            mispronunciation = city.commonMispronunciation,
                            cityReference = city
                        )
                    )
                }
            }
        }

        return items.distinctBy { it.id }
    }

    private fun generateInitialFlashcards(): List<FlashcardItem> {
        val list = mutableListOf<FlashcardItem>()

        // Add tricky cities
        USGeographyData.trickyCities.forEach { city ->
            list.add(
                FlashcardItem(
                    id = "card_${city.name}_${city.stateCode}",
                    title = city.name,
                    subtitle = city.stateName,
                    phonetic = city.phonetic,
                    ipa = city.ipa,
                    syllables = city.syllables,
                    stressIndex = city.stressIndex,
                    audioText = "${city.name}, ${city.stateName}",
                    tip = city.pronunciationTip,
                    commonMispronunciation = city.commonMispronunciation
                )
            )
        }

        // Add states with tricky pronunciations
        val trickyStates = listOf("AR", "IL", "OR", "NV", "MO", "IA", "ID", "CT", "MA", "CO")
        USGeographyData.states.filter { trickyStates.contains(it.id) }.forEach { state ->
            list.add(
                FlashcardItem(
                    id = "card_state_${state.id}",
                    title = state.name,
                    subtitle = "US State (${state.region.displayName})",
                    phonetic = state.phonetic,
                    ipa = state.ipa,
                    syllables = state.syllables,
                    stressIndex = state.stressIndex,
                    audioText = state.name,
                    tip = state.pronunciationTips,
                    commonMispronunciation = "Capital: ${state.capital.name} (${state.capital.phonetic})"
                )
            )
        }

        return list.shuffled()
    }

    override fun onCleared() {
        super.onCleared()
        ttsEngine.shutdown()
    }
}
