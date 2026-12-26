package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.GeminiPronunciationService
import com.example.data.model.AiAnalysisUiState
import com.example.data.model.AiCoachUiState
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

private const val TAG = "AiPronunciationVM"

class AiPronunciationViewModel(
    private val service: GeminiPronunciationService = GeminiPronunciationService()
) : ViewModel() {

    private val _analysisState = MutableStateFlow<AiAnalysisUiState>(AiAnalysisUiState.Idle)
    val analysisState: StateFlow<AiAnalysisUiState> = _analysisState.asStateFlow()

    private val _coachState = MutableStateFlow<AiCoachUiState>(AiCoachUiState.Idle)
    val coachState: StateFlow<AiCoachUiState> = _coachState.asStateFlow()

    private val _coachQuestion = MutableStateFlow("")
    val coachQuestion: StateFlow<String> = _coachQuestion.asStateFlow()

    private var analysisJob: Job? = null
    private var coachJob: Job? = null

    fun setCoachQuestion(question: String) {
        _coachQuestion.value = question
    }

    fun analyzePlace(city: String, state: String) {
        val trimmedCity = city.trim()
        val trimmedState = state.trim()
        if (trimmedCity.isEmpty() && trimmedState.isEmpty()) {
            _analysisState.value = AiAnalysisUiState.Error(
                "Enter a US city, town, or state name first."
            )
            return
        }

        analysisJob?.cancel()
        analysisJob = viewModelScope.launch {
            _analysisState.value = AiAnalysisUiState.Loading
            try {
                val result = service.analyzePlace(trimmedCity, trimmedState)
                _analysisState.value = AiAnalysisUiState.Success(result)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI pronunciation analysis timed out after fallback attempt", e)
                _analysisState.value = AiAnalysisUiState.Error(
                    "Pronunciation analysis timed out. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI pronunciation analysis failed", e)
                _analysisState.value = AiAnalysisUiState.Error(
                    e.localizedMessage ?: "Failed to generate AI pronunciation guide."
                )
            }
        }
    }

    fun askCoach(cityContext: String, stateContext: String) {
        val question = _coachQuestion.value.trim()
        if (question.isEmpty()) {
            _coachState.value = AiCoachUiState.Error(
                "Enter a question for the pronunciation coach."
            )
            return
        }

        val placeContext = listOf(cityContext.trim(), stateContext.trim())
            .filter { it.isNotEmpty() }
            .joinToString(", ")
            .ifEmpty { null }

        coachJob?.cancel()
        coachJob = viewModelScope.launch {
            _coachState.value = AiCoachUiState.Loading
            try {
                val fullText = service.askCoachStream(
                    question = question,
                    placeContext = placeContext,
                    onReset = { _coachState.value = AiCoachUiState.Loading },
                    onChunk = { accumulated -> _coachState.value = AiCoachUiState.Streaming(accumulated) }
                )
                if (fullText.isNotBlank()) {
                    _coachState.value = AiCoachUiState.Success(fullText)
                } else {
                    _coachState.value = AiCoachUiState.Error(
                        "The AI coach returned an empty response."
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI coach request timed out after fallback attempt", e)
                _coachState.value = AiCoachUiState.Error(
                    "The coach timed out. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI coach request failed", e)
                _coachState.value = AiCoachUiState.Error(
                    e.localizedMessage ?: "Failed to reach the AI pronunciation coach."
                )
            }
        }
    }

    fun clearAnalysis() {
        analysisJob?.cancel()
        _analysisState.value = AiAnalysisUiState.Idle
    }

    fun clearCoach() {
        coachJob?.cancel()
        _coachState.value = AiCoachUiState.Idle
    }
}
