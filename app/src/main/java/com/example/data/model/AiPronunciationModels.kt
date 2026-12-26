package com.example.data.model

data class AiPronunciationAnalysis(
    val placeName: String,
    val stateLabel: String,
    val phonetic: String,
    val ipa: String,
    val syllables: List<String>,
    val stressIndex: Int,
    val commonMispronunciation: String,
    val pronunciationTip: String,
    val etymology: String,
    val funFact: String
)

sealed interface AiAnalysisUiState {
    data object Idle : AiAnalysisUiState
    data object Loading : AiAnalysisUiState
    data class Success(val analysis: AiPronunciationAnalysis) : AiAnalysisUiState
    data class Error(val message: String) : AiAnalysisUiState
}

sealed interface AiCoachUiState {
    data object Idle : AiCoachUiState
    data object Loading : AiCoachUiState
    data class Streaming(val text: String) : AiCoachUiState
    data class Success(val text: String) : AiCoachUiState
    data class Error(val message: String) : AiCoachUiState
}
